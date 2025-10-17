package com.animalrescue.mapper;

import com.animalrescue.dto.AdoptListDto;
import com.animalrescue.entity.Adopt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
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
public interface AdoptMapper extends BaseMapper<Adopt> {

    @Select("" +
            "SELECT\n" +
            "\tu.NAME,\n" +
            "\tu.phone,\n" +
            "\tu.age,\n" +
            "\tu.sex,\n" +
            "\tu.address,\n" +
            "\tu.cardId,\n" +
            "\tu.volunteer,\n" +
            "\ta.animalName,\n" +
            "\ta.animalImage,\n" +
            "\ta.nickName,\n" +
            "\tad.adoptId,\n" +
            "\tad.apply \n" +
            "FROM\n" +
            "\tadopt ad\n" +
            "\tLEFT JOIN `user` u ON ad.userId = u.userId\n" +
            "\tLEFT JOIN animal a ON a.animalId = ad.animalId limit #{currentPage},#{pageSize}" +
            "")
    List<AdoptListDto> getAllAdopt(@Param("currentPage") Integer currentPage,@Param("pageSize") Integer pageSize);

    @Select("" +
            "SELECT\n" +
            "\tu.NAME,\n" +
            "\tu.phone,\n" +
            "\tu.age,\n" +
            "\tu.sex,\n" +
            "\tu.address,\n" +
            "\tu.cardId,\n" +
            "\tu.volunteer,\n" +
            "\ta.animalName,\n" +
            "\ta.animalImage,\n" +
            "\ta.nickName,\n" +
            "\tad.adoptId,\n" +
            "\tad.apply \n" +
            "FROM\n" +
            "\tadopt ad\n" +
            "\tLEFT JOIN `user` u ON ad.userId = u.userId\n" +
            "\tLEFT JOIN animal a ON a.animalId = ad.animalId where ad.apply = #{apply}" +
            "")
    List<AdoptListDto> getAdoptByApply(@Param("apply") Integer apply);
}
