package com.sw.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 订单项
 * order_item
 */
@Data
public class OrderItem implements Serializable {
    /**
     * 订单项ID
     */
    private Long orderItemId;

    /**
     * 店铺id
     */
    private Long shopId;

    /**
     * 订单order_number
     */
    private String orderNumber;

    /**
     * 产品ID
     */
    private Long prodId;

    /**
     * 产品SkuID
     */
    private Long skuId;

    /**
     * 购物车产品个数
     */
    private Integer prodCount;

    /**
     * 产品名称
     */
    private String prodName;

    /**
     * sku名称
     */
    private String skuName;

    /**
     * 产品主图片路径
     */
    private String pic;

    /**
     * 产品价格
     */
    private BigDecimal price;

    /**
     * 商品总金额
     */
    private BigDecimal productTotalAmount;

    /**
     * 购物时间
     */
    private Date createTime;

    /**
     * 评论状态： 0 未评价  1 已评价
     */
    private Integer commSts;

    private static final long serialVersionUID = 1L;
}