package com.sw.domain;

import java.io.Serializable;
import lombok.Data;

/**
 * prod_prop
 */
@Data
public class ProdProp implements Serializable {
    /**
     * 属性id
     */
    private Long propId;

    /**
     * 属性名称
     */
    private String propName;

    /**
     * ProdPropRule 1:销售属性(规格); 2:参数属性;
     */
    private Integer rule;

    /**
     * 店铺id
     */
    private Long shopId;

    private static final long serialVersionUID = 1L;
}