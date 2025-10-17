package com.animalrescue.controller;


import com.animalrescue.dto.AdoptListDto;
import com.animalrescue.dto.PageDto;
import com.animalrescue.entity.Adopt;
import com.animalrescue.service.AdoptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  领养
 * </p>
 *
 * @author ${author}
 * @since 2025-02-20
 */
@RestController
@RequestMapping("/api/adopt")
public class AdoptController {

    @Autowired
    AdoptService adoptService;

    /**
     * 获取所有领养申请
     * @param currentPage
     * @param pageSize
     * @return
     */
    @GetMapping("/getAllAdopt/{currentPage}/{pageSize}")
    public PageDto getAllAdopt(@PathVariable Integer currentPage, @PathVariable Integer pageSize){
        return adoptService.getAllAdopt(currentPage, pageSize);
    }

    /**
     * 根据状态获取 领养申请
     * @param apply
     * @return
     */
    @GetMapping("/getAdoptByApply/{apply}")
    public List<AdoptListDto> getAdoptByApply(@PathVariable Integer apply){
        return adoptService.getAdoptByApply(apply);
    }

    /**
     * 修改领养状态
     * @param adoptId
     * @param apply
     * @return
     */
    @GetMapping("/updateAdoptApply/{adoptId}/{apply}")
    public PageDto updateAdoptApply(@PathVariable Integer adoptId , @PathVariable Integer apply){
        return adoptService.updateAdoptApply(adoptId , apply);
    }

    /**
     * 申请领养
     * @param animalId
     * @param userId
     */
    @GetMapping("/applyAdopt/{animalId}/{userId}")
    public void applyAdopt(@PathVariable Integer animalId , @PathVariable Integer userId){
        adoptService.applyAdopt(animalId , userId);
    }

}

