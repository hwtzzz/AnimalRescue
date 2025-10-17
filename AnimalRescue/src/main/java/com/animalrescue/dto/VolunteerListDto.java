package com.animalrescue.dto;

import com.animalrescue.config.AppConsts;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 创建于  2025-02-21
 *
 * @Version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VolunteerListDto {

    private Integer volunteerId;

    /**
     * 申请人
     */
    private Integer userId;

    /**
     * 申请状态1申请中 2申请失败 3申请成功
     */
    private Integer status;

    /**
     * 申请时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = AppConsts.dateTimeFormatPattern, timezone = "GMT+8")
    @DateTimeFormat(pattern = AppConsts.dateTimeFormatPattern)
    private Date applyTime;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 姓名
     */
    private String name;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 电话
     */
    private String phone;

    /**
     * 身份证号
     */
    private String cardId;

    /**
     * 地址
     */
    private String address;

    /**
     * 性别
     */
    private Integer sex;

}
