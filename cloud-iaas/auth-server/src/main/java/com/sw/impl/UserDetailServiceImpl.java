package com.sw.impl;

import com.sw.constant.AuthConstants;
import com.sw.factory.LoginStrategyFactory;
import com.sw.strategy.LoginStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * 项目自己的认证流程UserDetailServiceImpl
 */
@Service
public class UserDetailServiceImpl implements UserDetailsService {


    /**
     * 在这里编写我们自己的token的认证流程
     * 考虑到后期可能会有多种登录系统(商城系统/后台系统/小程序系统)，所以这里采用了工厂策略模式
     * @param username
     * @return
     * @throws UsernameNotFoundException
     */
    @Autowired
    private LoginStrategyFactory loginStrategyFactory;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 获取请求对象
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        // 从请求头中获取登录类型
        String loginType = request.getHeader(AuthConstants.LOGIN_TYPE);
        // 判断请求来自于哪个系统
        /*if (AuthConstants.SYS_USER_LOGIN.equals(loginType)) {
            // 商城后台管理系统流程
        } else {
            // 商城用户购物系统流程
        }*/
        if (!StringUtils.hasText(loginType)) {
            throw new InternalAuthenticationServiceException("非法登录，登录类型不匹配");
        }
        // 通过登录策略工厂获取具体的登录策略对象
        LoginStrategy instance = loginStrategyFactory.getInstance(loginType);
        return instance.realLogin(username);
    }
}
