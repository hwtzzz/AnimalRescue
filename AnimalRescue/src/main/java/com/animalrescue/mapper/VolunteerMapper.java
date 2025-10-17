package com.animalrescue.mapper;

import com.animalrescue.dto.VolunteerListDto;
import com.animalrescue.entity.Volunteer;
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
public interface VolunteerMapper extends BaseMapper<Volunteer> {

    @Select("" +
            "SELECT\n" +
            "\tv.applyTime,\n" +
            "\tv.`status`,\n" +
            "\tv.userId,\n" +
            "\tv.volunteerId,\n" +
            "\tu.username,\n" +
            "\tu.avatar,\n" +
            "\tu.NAME,\n" +
            "\tu.age,\n" +
            "\tu.phone,\n" +
            "\tu.cardId,\n" +
            "\tu.address,\n" +
            "\tu.sex \n" +
            "FROM\n" +
            "\tvolunteer v\n" +
            "\tLEFT JOIN `user` u ON v.userId = u.userId limit #{currentPage},#{pageSize}" +
            "")
    List<VolunteerListDto> getAllVolunteer(@Param("currentPage") Integer currentPage,@Param("pageSize") Integer pageSize);

    @Select("" +
            "SELECT\n" +
            "\tv.applyTime,\n" +
            "\tv.`status`,\n" +
            "\tv.userId,\n" +
            "\tv.volunteerId,\n" +
            "\tu.username,\n" +
            "\tu.avatar,\n" +
            "\tu.NAME,\n" +
            "\tu.age,\n" +
            "\tu.phone,\n" +
            "\tu.cardId,\n" +
            "\tu.address,\n" +
            "\tu.sex \n" +
            "FROM\n" +
            "\tvolunteer v\n" +
            "\tLEFT JOIN `user` u ON v.userId = u.userId \n" +
            "WHERE\n" +
            "\tv.`status` = #{status}" +
            "")
    List<VolunteerListDto> getVolunteerByStatus(@Param("status") Integer status);
}
