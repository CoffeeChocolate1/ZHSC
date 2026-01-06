package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户配送地址
 * member_addr
 */
@Data
public class MemberAddr implements Serializable {
    /**
     * ID
     */
    private Long addrId;

    /**
     * 用户ID
     */
    private String openId;

    /**
     * 收货人
     */
    private String receiver;

    /**
     * 省ID
     */
    private Long provinceId;

    /**
     * 省
     */
    private String province;

    /**
     * 城市
     */
    private String city;

    /**
     * 城市ID
     */
    private Long cityId;

    /**
     * 区
     */
    private String area;

    /**
     * 区ID
     */
    private Long areaId;

    /**
     * 邮编
     */
    private String postCode;

    /**
     * 地址
     */
    private String addr;

    /**
     * 手机
     */
    private String mobile;

    /**
     * 状态,1正常，0无效
     */
    private Integer status;

    /**
     * 是否默认地址 1是
     */
    private Integer commonAddr;

    /**
     * 建立时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}