package com.sw.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 请求白名单配置类
 */

@Data
@Component
@AllArgsConstructor
@NoArgsConstructor
@RefreshScope
@ConfigurationProperties(prefix = "gateway.white")
public class WhiteUrlsConfig {

    /**
     * 放行的路径集合
     */
    private List<String> allowUrls;
}
