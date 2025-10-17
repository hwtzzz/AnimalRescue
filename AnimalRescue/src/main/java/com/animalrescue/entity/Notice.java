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
 * 公告
 * </p>
 *
 * @since 2025-02-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("notice")
public class Notice implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "noticeId", type = IdType.AUTO)
    private Integer noticeId;

    /**
     * 发布内容
     */
    private String content;

    /**
     * 发布时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = AppConsts.dateTimeMinuteFormatPattern, timezone = "GMT+8")
    @DateTimeFormat(pattern = AppConsts.dateTimeMinuteFormatPattern)
    private Date publishTime;

    /**
     * 公告标题
     */
    private String title;

    /**
     * 公告图片
     */
    private String image;


}
