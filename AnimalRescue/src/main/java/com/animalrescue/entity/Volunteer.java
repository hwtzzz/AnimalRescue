package com.animalrescue.entity;

import com.animalrescue.config.AppConsts;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.Version;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * <p>
 * 志愿者申请
 * </p>
 *
 * @since 2025-02-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("volunteer")
public class Volunteer implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "volunteerId", type = IdType.AUTO)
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


}
