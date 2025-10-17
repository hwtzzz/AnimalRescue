package com.animalrescue.controller;


import com.animalrescue.dto.AnimalListDto;
import com.animalrescue.dto.PageDto;
import com.animalrescue.entity.Animal;
import com.animalrescue.service.AnimalService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 动物
 * </p>
 *
 * @since 2025-02-20
 */
@RestController
@RequestMapping("/api/animal")
public class AnimalController {

    @Autowired
    AnimalService animalService;


    /**
     * 获取所有动物 分页
     *
     * @param currentPage
     * @param pageSize
     * @return
     */
    @GetMapping("/getAllAnimal/{currentPage}/{pageSize}")
    public PageDto getAllAnimal(@PathVariable Integer currentPage, @PathVariable Integer pageSize) {
        return animalService.getAllAnimal(currentPage, pageSize);
    }

    /**
     * 修改动物信息
     *
     * @param animal
     */
    @PostMapping("/updateAnimal")
    public void updateAnimal(@RequestBody Animal animal) {
        animalService.updateAnimal(animal);
    }

    /**
     * 添加动物
     *
     * @param animal
     * @return
     */
    @PostMapping("/addAnimal")
    public PageDto addanimal(@RequestBody Animal animal) {
        return animalService.addAnimal(animal);
    }

    /**
     * 删除动物信息
     *
     * @param animalId
     * @return
     */
    @GetMapping("/deleteAnimal/{animalId}")
    public PageDto deleteAnimal(@PathVariable Integer animalId) {
        return animalService.deleteAnimal(animalId);
    }

    /**
     * 查找动物
     *
     * @param name
     * @return
     */
    @GetMapping("/searchAnimal/{name}")
    public List<AnimalListDto> searchAnimal(@PathVariable String name) {
        return animalService.searchAnimal(name);
    }

    //前台使用
    @GetMapping("/getAnimalList")
    public List<Animal> getAnimalList() {
        return animalService.getAnimalList();
    }

    /**
     * 领养中心列表
     * @return
     */
    @GetMapping("/getAnimalListNotAdopt")
    public List<Animal> getAnimalListNotAdopt() {
        return animalService.getAnimalListNotAdopt();
    }

    /**
     * 已被救助的动物
     * @return
     */
    @GetMapping("/getAnimalListAdopt")
    public List<AnimalListDto> getAnimalListAdopt() {
        return animalService.getAnimalListAdopt();
    }

}

