package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户表
 * member
 */
@Data
public class Member implements Serializable {
    /**
     * 会员表的主键
     */
    private Integer id;

    /**
     * ID
     */
    private String openId;

    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 用户邮箱
     */
    private String userMail;

    /**
     * 支付密码
     */
    private String payPassword;

    /**
     * 手机号码
     */
    private String userMobile;

    /**
     * 修改时间
     */
    private Date updateTime;

    /**
     * 注册时间
     */
    private Date createTime;

    /**
     * 注册IP
     */
    private String userRegip;

    /**
     * 最后登录时间
     */
    private Date userLasttime;

    /**
     * 最后登录IP
     */
    private String userLastip;

    /**
     * M(男) or F(女)
     */
    private String sex;

    /**
     * 例如：2009-11-27
     */
    private String birthDate;

    /**
     * 头像图片路径
     */
    private String pic;

    /**
     * 状态 1 正常 0 无效
     */
    private Integer status;

    /**
     * 用户积分
     */
    private Integer score;

    private static final long serialVersionUID = 1L;
}