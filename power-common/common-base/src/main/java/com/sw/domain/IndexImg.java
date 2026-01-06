package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 主页轮播图
 * index_img
 */
@Data
public class IndexImg implements Serializable {
    /**
     * 主键
     */
    private Long imgId;

    /**
     * 店铺ID
     */
    private Long shopId;

    /**
     * 图片
     */
    private String imgUrl;

    /**
     * 说明文字,描述
     */
    private String des;

    /**
     * 标题
     */
    private String title;

    /**
     * 链接
     */
    private String link;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 顺序
     */
    private Integer seq;

    /**
     * 上传时间
     */
    private Date createTime;

    /**
     * 关联
     */
    private Long prodId;

    /**
     * 关联商品类型，0已关联商品,-1未关联商品
     */
    private Integer type;

    private static final long serialVersionUID = 1L;
}