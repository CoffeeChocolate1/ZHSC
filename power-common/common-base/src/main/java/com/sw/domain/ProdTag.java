package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 商品分组表
 * prod_tag
 */
@Data
public class ProdTag implements Serializable {
    /**
     * 分组标签id
     */
    private Long id;

    /**
     * 分组标题
     */
    private String title;

    /**
     * 状态(1为正常,0为删除)
     */
    private Integer status;

    /**
     * 列表样式(0:一列一个,1:一列两个,2:一列三个)
     */
    private Integer style;

    /**
     * 排序
     */
    private Integer seq;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}