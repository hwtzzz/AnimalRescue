package com.animalrescue.entity;

import com.animalrescue.config.AppConsts;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 创建于  2025-02-21
 *
 * @Version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginInfo {

    @TableId(value = "loginId", type = IdType.AUTO)
    private Integer loginId;

    //登录时间
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = AppConsts.dateTimeFormatPattern, timezone = "GMT+8")
    @DateTimeFormat(pattern = AppConsts.dateTimeFormatPattern)
    private Date loginTime;

    //登录人用户名
    private String loginUsername;

    //登录人姓名
    private String loginName;

    //登录人电话
    private String phone;

    //登录的角色 1学生 2专家
    private Integer role;

}
