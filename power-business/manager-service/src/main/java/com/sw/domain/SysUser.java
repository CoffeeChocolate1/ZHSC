package com.sw.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.List;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 系统用户
 * sys_user
 */
@Data
public class SysUser implements Serializable {

    @TableId
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 状态  0：禁用   1：正常
     */
    private Byte status;

    /**
     * 创建者ID
     */
    private Long createUserId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 用户所在的商城Id
     */
    private Long shopId;

    ///////////////// 新增管理员   ///////////////////
    @TableField(exist = false)
    private List<Long> roleIdList;

    private static final long serialVersionUID = 1L;
}