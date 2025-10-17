package com.animalrescue.dto;

import com.animalrescue.entity.Animal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 创建于  2025-02-21
 *
 * @Version: 1.0
 */
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AnimalListDto extends Animal {

    /**
     * 领养人信息
     */
    private String userInfo;

}
