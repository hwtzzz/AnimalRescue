package com.animalrescue.mapper;

import com.animalrescue.dto.AnimalListDto;
import com.animalrescue.entity.Animal;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author ${author}
 * @since 2025-02-20
 */
@Mapper
public interface AnimalMapper extends BaseMapper<Animal> {

    @Select("" +
            "SELECT\n" +
            "\ta.*,\n" +
            "\tu.NAME AS userInfo \n" +
            "FROM\n" +
            "\tanimal a\n" +
            "\tLEFT JOIN USER u ON a.userId = u.userId \n" +
            "WHERE\n" +
            "\tadopt = 2" +
            "")
    List<AnimalListDto> getAnimalListAdopt();
}
