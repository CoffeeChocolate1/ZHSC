package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * member_collection
 */
@Data
public class MemberCollection implements Serializable {
    /**
     * 收藏表
     */
    private Long id;

    /**
     * 商品id
     */
    private Long prodId;

    /**
     * 用户id
     */
    private String openId;

    /**
     * 收藏时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}