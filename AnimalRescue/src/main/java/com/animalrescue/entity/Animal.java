package com.animalrescue.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.Version;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 动物信息
 * </p>
 *
 * @since 2025-02-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("animal")
public class Animal implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "animalId", type = IdType.AUTO)
    private Integer animalId;

    /**
     * 动物名称
     */
    private String animalName;

    /**
     * 动物昵称
     */
    private String nickName;

    /**
     * 动物体重
     */
    private String weight;

    /**
     * 是否注射疫苗 1已注射 2未注射
     */
    private Integer vaccine;

    /**
     * 性别
     */
    private Integer sex;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 动物图片
     */
    private String animalImage;

    /**
     * 是否被领养 1未领养  2已领养
     */
    private Integer adopt;

    /**
     * 领养人信息
     */
    private Integer userId;


}
