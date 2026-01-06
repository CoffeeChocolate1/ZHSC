package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 短信记录表
 * sms_log
 */
@Data
public class SmsLog implements Serializable {
    /**
     * ID
     */
    private Long id;

    /**
     * 用户id
     */
    private String openId;

    /**
     * 手机号码
     */
    private String userPhone;

    /**
     * 短信模板
     */
    private String templateId;

    /**
     * 手机验证码
     */
    private String mobileCode;

    /**
     * 发送时间
     */
    private Date createTime;

    /**
     * 发送短信返回码
     */
    private String responseCode;

    /**
     * 状态  1:有效  0：失效
     */
    private Integer status;

    private static final long serialVersionUID = 1L;
}