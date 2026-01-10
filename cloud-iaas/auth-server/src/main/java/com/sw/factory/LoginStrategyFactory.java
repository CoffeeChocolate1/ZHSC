package com.sw.factory;

import com.sw.strategy.LoginStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 登录策略工厂类
 */
@Component
public class LoginStrategyFactory {

    @Autowired
    private Map<String,LoginStrategy> loginStrategyMap = new HashMap<>();

    /**
     * 根据用户登录类型获取具体的登录策略
     * Spring 启动时会自动把“所有实现类”注入到 loginStrategyMap，key 就是容器的value。
     * 等价于：
     * "sysUserLogin"     -> SysUserLoginStrategy实例
     * "memberLogin"      -> MemberLoginStrategy 实例
     *
     * 所以需要在SysUserLoginStratery类上添加注解@Service(AuthConstants.SYS_USER_LOGIN)
     * AuthConstants.SYS_USER_LOGIN的常量值就是sysUserLogin
     *
     * @param loginType
     * @return
     */
    public LoginStrategy getInstance(String loginType) {
        return loginStrategyMap.get(loginType);
    }
}
