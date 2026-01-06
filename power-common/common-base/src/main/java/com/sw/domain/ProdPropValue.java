package com.sw.domain;

import java.io.Serializable;
import lombok.Data;

/**
 * prod_prop_value
 */
@Data
public class ProdPropValue implements Serializable {
    /**
     * 属性值ID
     */
    private Long valueId;

    /**
     * 属性值名称
     */
    private String propValue;

    /**
     * 属性ID
     */
    private Long propId;

    private static final long serialVersionUID = 1L;
}