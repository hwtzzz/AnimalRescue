package com.animalrescue.service;

import com.animalrescue.dto.AdoptListDto;
import com.animalrescue.dto.PageDto;
import com.animalrescue.entity.Adopt;
import com.animalrescue.entity.Animal;
import com.animalrescue.mapper.AdoptMapper;
import com.animalrescue.mapper.AnimalMapper;
import com.animalrescue.utils.UserFriendlyException;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
public class AdoptService {

    @Autowired
    AdoptMapper adoptMapper;
    @Autowired
    AnimalMapper animalMapper;

    public PageDto getAllAdopt(Integer currentPage, Integer pageSize) {
        PageDto pageDto = new PageDto();
        List<AdoptListDto> list = adoptMapper.getAllAdopt(currentPage - 1, pageSize);
        pageDto.setRecords(list);
        pageDto.setTotal(list.size());
        return pageDto;
    }

    public List<AdoptListDto> getAdoptByApply(Integer apply) {
        return adoptMapper.getAdoptByApply(apply);
    }

    public PageDto updateAdoptApply(Integer adoptId, Integer apply) {
        Adopt adopt = adoptMapper.selectById(adoptId);
        adopt.setApply(apply);
        adoptMapper.updateById(adopt);
        if (apply == 2) {
            Animal animal = animalMapper.selectById(adopt.getAnimalId());
            animal.setAdopt(2);
            animal.setUserId(adopt.getUserId());
            animalMapper.updateById(animal);
        }
        return getAllAdopt(1, 5);
    }

    public void applyAdopt(Integer animalId, Integer userId) {
        Adopt adopt = adoptMapper.selectOne(new LambdaQueryWrapper<Adopt>()
                .eq(Adopt::getAnimalId, animalId)
                .eq(Adopt::getUserId, userId)
                .eq(Adopt::getApply, 1));
        UserFriendlyException.throwException(adopt != null , "您已提交此动物的领养申请!");
        Adopt a = new Adopt();
        a.setUserId(userId);
        a.setAnimalId(animalId);
        a.setApply(1);
        adoptMapper.insert(a);
    }

}
