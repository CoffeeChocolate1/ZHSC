package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 购物车
 * basket
 */
@Data
public class Basket implements Serializable {
    /**
     * 主键
     */
    private Long basketId;

    /**
     * 店铺ID
     */
    private Long shopId;

    /**
     * 产品ID
     */
    private Long prodId;

    /**
     * SkuID
     */
    private Long skuId;

    /**
     * 用户ID
     */
    private String openId;

    /**
     * 购物车产品个数
     */
    private Integer prodCount;

    /**
     * 购物时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}