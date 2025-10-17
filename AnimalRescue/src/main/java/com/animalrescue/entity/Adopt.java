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
 * 领养
 * </p>
 *
 * @since 2025-02-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("adopt")
public class Adopt implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "adoptId", type = IdType.AUTO)
    private Integer adoptId;

    /**
     * 领养人
     */
    private Integer userId;

    /**
     * 动物
     */
    private Integer animalId;

    /**
     * 申请状态 1申请中 2同意 3拒绝
     */
    private Integer apply;


}
