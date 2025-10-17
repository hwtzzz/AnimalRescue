package com.animalrescue.service;

import com.animalrescue.dto.PageDto;
import com.animalrescue.dto.VolunteerListDto;
import com.animalrescue.entity.User;
import com.animalrescue.entity.Volunteer;
import com.animalrescue.mapper.UserMapper;
import com.animalrescue.mapper.VolunteerMapper;
import com.animalrescue.utils.UserFriendlyException;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-02-20
 */
@Service
public class VolunteerService {

    @Autowired
    VolunteerMapper volunteerMapper;
    @Autowired
    UserMapper userMapper;

    public PageDto getAllVolunteer(Integer currentPage, Integer pageSize) {
        PageDto pageDto = new PageDto();
        List<VolunteerListDto> list = volunteerMapper.getAllVolunteer(currentPage - 1, pageSize);
        pageDto.setRecords(list);
        pageDto.setTotal(list.size());
        return pageDto;
    }

    public PageDto updateVolunteerStatus(Integer volunteerId, Integer status) {
        //修改申请状态
        Volunteer volunteer = volunteerMapper.selectById(volunteerId);
        volunteer.setStatus(status);
        volunteerMapper.updateById(volunteer);
        //如果是申请成功 就修改用户的状态
        if (status == 3) {
            User user = userMapper.selectById(volunteer.getUserId());
            user.setVolunteer(1);
            userMapper.updateById(user);
        }
        if (status == 2) {
            User user = userMapper.selectById(volunteer.getUserId());
            user.setVolunteer(3);
            userMapper.updateById(user);
        }
        return getAllVolunteer(1, 5);
    }

    public void addVolunteer(Integer userId) {
        //查看是不是有申请信息
        Volunteer volunteer = volunteerMapper.selectOne(new LambdaQueryWrapper<Volunteer>()
                .eq(Volunteer::getUserId, userId)
                .eq(Volunteer::getStatus, 1));
        UserFriendlyException.throwException(volunteer != null, "您已在申请中,请等待管理员审核!");
        //插入申请信息
        Volunteer v = new Volunteer();
        v.setUserId(userId);
        v.setStatus(1);
        v.setApplyTime(new Date());
        volunteerMapper.insert(v);
    }

    public PageDto getVolunteerByStatus(Integer status) {
        PageDto pageDto = new PageDto();
        List<VolunteerListDto> list = volunteerMapper.getVolunteerByStatus(status);
        pageDto.setRecords(list);
        pageDto.setTotal(list.size());
        return pageDto;
    }
}
