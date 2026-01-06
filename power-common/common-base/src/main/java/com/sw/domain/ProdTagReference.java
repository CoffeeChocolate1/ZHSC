package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * prod_tag_reference
 */
@Data
public class ProdTagReference implements Serializable {
    /**
     * 分组引用id
     */
    private Long referenceId;

    /**
     * 店铺id
     */
    private Long shopId;

    /**
     * 标签id
     */
    private Long tagId;

    /**
     * 商品id
     */
    private Long prodId;

    /**
     * 状态(1:正常,0:删除)
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}