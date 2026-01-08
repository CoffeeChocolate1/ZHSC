package com.sw.filter;



import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sw.config.WhiteUrlsConfig;
import com.sw.constant.AuthConstants;
import com.sw.constant.BusinessEnum;
import com.sw.constant.HttpConstants;
import com.sw.model.Result;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Date;

/**
 * 配置全局Token过滤器
 * 前后端约定好令牌的存放位置：放在请求头里面的Authorization中，格式为bearer token
 */
@Component
@Slf4j
public class AuthFilter implements GlobalFilter, Ordered {

    /**
     * 校验token的流程
     * 1，获取请求路径
     * 2，判断路径是否可以放行
     *    放行--不需要身份验证
     *    不放行--验证身份
     * @param exchange
     * @param chain
     * @return
     */

    @Autowired
    private WhiteUrlsConfig whiteUrlsConfig;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //获取请求对象
        ServerHttpRequest request = exchange.getRequest();
        //获取请求路径
        String path = request.getPath().toString();
        //判断是否需要放行(配置一个需要放行路径的白名单,可以在配置文件yml中编写，但是配置文件中的配置参数需要被读取出来，所以需要在写一个相应的配置类,有了配置类之后就可以通过注入得方式来获取到配置文件得参数值)
         if (whiteUrlsConfig.getAllowUrls().contains(path)){
            //请求路径包含在白名单中，可以直接放行
             return chain.filter(exchange);

         }
        //请求路径不包含在白名单中，需要在在请求头中获取token验证身份
        String authorizationValue =  request.getHeaders().getFirst(AuthConstants.AUTHORIZATION);
         //判断是否有值
        if (StringUtils.hasText(authorizationValue)){
            //从Authorization中获取token
            String tokenValue = authorizationValue.replaceFirst(AuthConstants.BEARER,"");
            //判断token是否在redis中存在
            if (StringUtils.hasText(tokenValue) && stringRedisTemplate.hasKey(AuthConstants.LOGIN_TOKEN_PREFIX + tokenValue)){
                //身份验证通过-放行
                return chain.filter(exchange);

            }
        }
        //验证不通过
        log.error("拦截到非法请求，时间:{},请求路径:{}",new Date(),path);
        //返回给前端响应信息
        ServerHttpResponse response = exchange.getResponse();
        response.getHeaders().set(HttpConstants.CONTENT_TYPE,HttpConstants.APPLICATION_JSON);
        Result<Object> result = Result.fail(BusinessEnum.UN_AUTHORIZATION);
        //创建一个objectMapper对象
        ObjectMapper objectMapper = new ObjectMapper();
        byte[] bytes = new byte[0];
        try {
            bytes= objectMapper.writeValueAsBytes(result);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        DataBuffer dataBuffer = response.bufferFactory().wrap(bytes);
        return response.writeWith(Mono.just(dataBuffer));
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
