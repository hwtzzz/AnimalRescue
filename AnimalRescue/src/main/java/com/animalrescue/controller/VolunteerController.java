package com.animalrescue.controller;


import com.animalrescue.dto.PageDto;
import com.animalrescue.service.VolunteerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  志愿者申请
 * </p>
 *
 * @since 2025-02-20
 */
@RestController
@RequestMapping("/api/volunteer")
public class VolunteerController {

    @Autowired
    VolunteerService volunteerService;

    /**
     * 分页获取申请
     * @param currentPage
     * @param pageSize
     * @return
     */
    @GetMapping("getAllVolunteer/{currentPage}/{pageSize}")
    public PageDto getAllVolunteer(@PathVariable Integer currentPage , @PathVariable Integer pageSize){
        return volunteerService.getAllVolunteer(currentPage , pageSize);
    }

    /**
     * 根据状态获取
     * @param status
     * @return
     */
    @GetMapping("/getVolunteerByStatus/{status}")
    public PageDto getVolunteerByStatus(@PathVariable Integer status){
        return volunteerService.getVolunteerByStatus(status);
    }

    /**
     * 修改申请状态
     * @param volunteerId
     * @param status
     * @return
     */
    @GetMapping("/updateVolunteerStatus/{volunteerId}/{status}")
    public PageDto updateVolunteerStatus(@PathVariable Integer volunteerId , @PathVariable Integer status){
        return volunteerService.updateVolunteerStatus(volunteerId , status);
    }

    /**
     * 申请成为志愿者
     * @param userId
     */
    @GetMapping("/addVolunteer/{userId}")
    public void addVolunteer(@PathVariable Integer userId){
        volunteerService.addVolunteer(userId);
    }

}

