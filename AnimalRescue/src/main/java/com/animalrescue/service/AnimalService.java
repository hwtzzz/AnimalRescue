package com.animalrescue.service;

import com.animalrescue.dto.AnimalListDto;
import com.animalrescue.dto.PageDto;
import com.animalrescue.entity.Animal;
import com.animalrescue.entity.User;
import com.animalrescue.mapper.AnimalMapper;
import com.animalrescue.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-02-20
 */
@Service
public class AnimalService {

    @Autowired
    AnimalMapper animalMapper;
    @Autowired
    UserMapper userMapper;

    public PageDto getAllAnimal(Integer currentPage, Integer pageSize) {
        Page<Animal> page = new Page<>(currentPage, pageSize);
        PageDto dto = new PageDto();
        Page<Animal> animalListPage = animalMapper.selectPage(page, null);
        List<Animal> records = animalListPage.getRecords();
        dto.setTotal((int) animalListPage.getTotal());
        List<AnimalListDto> animalListDto = getAnimalListDto(records);
        dto.setRecords(animalListDto);
        return dto;
    }


    public void updateAnimal(Animal animal) {
        animalMapper.updateById(animal);
    }

    public PageDto addAnimal(Animal animal) {
        animalMapper.insert(animal);
        return getPageDto();
    }

    @Transactional(rollbackFor = Exception.class)
    public PageDto deleteAnimal(Integer animalId) {
        animalMapper.deleteById(animalId);
        return getPageDto();
    }

    private PageDto getPageDto() {
        PageDto dto = new PageDto();
        Page<Animal> page = new Page<>(1, 5);
        Page<Animal> animalPage = animalMapper.selectPage(page, null);
        List<AnimalListDto> animalListDto = getAnimalListDto(animalPage.getRecords());
        dto.setRecords(animalListDto);
        dto.setTotal((int) animalPage.getTotal());
        return dto;
    }

    public List<AnimalListDto> getAnimalListDto(List<Animal> animalList) {
        ArrayList<AnimalListDto> animalListDtos = new ArrayList<>();
        for (Animal animal : animalList) {
            AnimalListDto animalListDto = new AnimalListDto();
            BeanUtils.copyProperties(animal, animalListDto);
            if (animal.getUserId() != null) {
                User user = userMapper.selectById(animal.getUserId());
                animalListDto.setUserInfo(user.getName() + "/" + user.getPhone());
            } else {
                animalListDto.setUserInfo("未领养");
            }
            animalListDtos.add(animalListDto);
        }
        return animalListDtos;
    }

    public List<AnimalListDto> searchAnimal(String name) {
        QueryWrapper<Animal> w = new QueryWrapper<>();
        if (StringUtils.isNotBlank(name)) {
            w.like("animalName", name);
        }
        List<Animal> animals = animalMapper.selectList(w);
        return getAnimalListDto(animals);
    }

    public List<Animal> getAnimalList() {
        return animalMapper.selectList(null)
                .stream()
                .limit(5)
                .collect(Collectors.toList());
    }


    public List<Animal> getAnimalListNotAdopt() {
        return animalMapper.selectList(new LambdaQueryWrapper<Animal>().eq(Animal::getAdopt , 1));
    }

    public List<AnimalListDto> getAnimalListAdopt() {
        return animalMapper.getAnimalListAdopt();
    }
}
