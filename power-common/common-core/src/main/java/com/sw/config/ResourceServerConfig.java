package com.sw.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sw.constant.BusinessEnum;
import com.sw.constant.HttpConstants;
//import com.sw.constant.ResourceConstants;
import com.sw.filter.TokenTranslationFilter;
import com.sw.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.PrintWriter;

/**
 * Spring Security安全框架的资源服务器配置类
 * 这个是 Spring-Security入口配置类，干的事情一句话概括：
 * “把每一个带 token 的请求拦下来，验完 token 再决定让不让他访问接口，否则统一返回 JSON 错误码。
 *
 * 这段代码已经在认证授权模块写过了，为啥还要在公共核心业务模块在写一遍呢？
 * 认证授权模块”里那段配置只对它自己（即 auth-server）生效；
 * “公共核心业务模块”里这段配置是给每一个独立的资源服务（order-service、pay-service …）用的
 * Spring Security 的作用域是进程内，WebSecurityConfigurerAdapter只对本进程里的容器生效
 * auth-server 的那条过滤器链管不到 order-service 里的请求
 */

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class ResourceServerConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private TokenTranslationFilter tokenTranslationFilter;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        // 关闭跨站请求伪造
        http.csrf().disable();
        // 关闭跨域请求
        http.cors().disable();
        // 关闭session策略
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);

        // 编写一个token解析过滤器，将token转换为security安全框架能够认证的用户信息，再存放到当前资源服务器的容器中
        //Spring Security的所有鉴权决策（要不要放行、有没有权限、谁是当前用户）都发生在过滤器链的后半段；
        //而UsernamePasswordAuthenticationFilter 正好是这条链里“最后一个负责建立 Authentication”的节点。
        //只有把自定义的 tokenTranslationFilter 插在它前面，才能保证：
        //一旦请求带 token，先由你把 token 换成 Authentication → 后面的鉴权环节才能看见“已登录用户”；

        http.addFilterBefore(tokenTranslationFilter, UsernamePasswordAuthenticationFilter.class);

        // 配置处理携带token但权限不足的请求
        http.exceptionHandling()
                .authenticationEntryPoint(authenticationEntryPoint()) // 处理没有携带token的请求
                .accessDeniedHandler(accessDeniedHandler()); // 处理携带token，但是权限不足的请求

        // 配置其它请求
        //ResourceConstants.RESOURCE_ALLOW_URLS中的都是Swagger中的请求路径，是需要放行的，不能被拦截
        //但是我们项目没有使用Swagger，所以这里就不配置这个参数
//        http.authorizeHttpRequests()
//                .antMatchers(ResourceConstants.RESOURCE_ALLOW_URLS)
//                .permitAll()
//                .anyRequest().authenticated();  // 除了需要放行的请求，都得需要进行身份的认证


        // 都得需要进行身份的认证
        http.authorizeRequests()
                .anyRequest().authenticated();


    }

    /**
     * 处理：请求没有携带token
     * @return
     */
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return (request, response, authException) -> {
            // 设置响应头信息
            response.setContentType(HttpConstants.APPLICATION_JSON);
            response.setCharacterEncoding(HttpConstants.UTF_8);

            // 创建项目统一响应结果对象
            Result<Object> result = Result.fail(BusinessEnum.UN_AUTHORIZATION);
            ObjectMapper objectMapper = new ObjectMapper();
            String s = objectMapper.writeValueAsString(result);
            PrintWriter writer = response.getWriter();
            writer.write(s);
            writer.flush();
            writer.close();
        };
    }

    /**
     * 处理请求中携带token但是权限不足的情况
     * @return
     */
    @Bean
    public AccessDeniedHandler accessDeniedHandler(){
        return (request, response, accessDeniedException) -> {
            // 设置响应头信息
            response.setContentType(HttpConstants.APPLICATION_JSON);
            response.setCharacterEncoding(HttpConstants.UTF_8);

            // 创建项目统一响应结果对象
            Result<Object> result = Result.fail(BusinessEnum.ACCESS_DENY_FAIL);
            ObjectMapper objectMapper = new ObjectMapper();
            String s = objectMapper.writeValueAsString(result);
            PrintWriter writer = response.getWriter();
            writer.write(s);
            writer.flush();
            writer.close();
        };
    }
}
