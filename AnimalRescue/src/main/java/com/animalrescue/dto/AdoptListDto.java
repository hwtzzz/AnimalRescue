package com.animalrescue.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 创建于  2025-02-21
 *
 * @Version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdoptListDto {

    private String name;

    private String phone;

    private Integer age;

    private String address;

    private Integer sex;

    private String cardId;

    private Integer volunteer;

    private String animalName;

    private String animalImage;

    private String nickName;

    private Integer adoptId;

    private Integer apply;

}
