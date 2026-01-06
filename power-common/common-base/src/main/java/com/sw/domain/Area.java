package com.sw.domain;

import java.io.Serializable;
import lombok.Data;

/**
 * area
 */
@Data
public class Area implements Serializable {
    private Long areaId;

    private String areaName;

    private Long parentId;

    private Integer level;

    private static final long serialVersionUID = 1L;
}