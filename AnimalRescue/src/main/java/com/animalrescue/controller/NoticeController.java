package com.animalrescue.controller;


import com.animalrescue.entity.Notice;
import com.animalrescue.service.NoticeService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  公告
 * </p>
 *
 * @since 2025-02-20
 */
@RestController
@RequestMapping("/api/notice")
public class NoticeController {

    @Autowired
    NoticeService noticeService;

    /**
     * 添加通知
     * @param notice
     * @return
     */
    @PostMapping("/addNotice")
    public Page<Notice> addNotice(@RequestBody Notice notice) {
        return noticeService.addNotice(notice);
    }

    /**
     * 修改通知
     * @param notice
     */
    @PostMapping("/updateNotice")
    public void updateNotice(@RequestBody Notice notice) {
        noticeService.updateNotice(notice);
    }

    /**
     * 获取所有通知 分页
     * @param currentPage
     * @param pageSize
     * @return
     */
    @GetMapping("/getAllNotice/{currentPage}/{pageSize}")
    public Page<Notice> getAllNotice(@PathVariable Integer currentPage, @PathVariable Integer pageSize) {
        return noticeService.getAllNotice(currentPage, pageSize);
    }

    /**
     * 删除通知
     * @param noticeId
     * @return
     */
    @GetMapping("/deleteNotice/{noticeId}")
    public Page<Notice> deleteNotice(@PathVariable Integer noticeId) {
        return noticeService.deleteNotice(noticeId);
    }

    /**
     * 查找通知
     * @param title
     * @return
     */
    @GetMapping("/searchNotice/{title}")
    public Page<Notice> searchNotice(@PathVariable String title) {
        return noticeService.searchNotice(title);
    }

    /**
     * 获取所有通知
     * @return
     */
    @GetMapping("/getNoticeList")
    public List<Notice> getNoticeList() {
        return noticeService.getNoticeList();
    }

    /**
     * 获取通知详情
     * @param noticeId
     * @return
     */
    @GetMapping("/getNoticeById/{noticeId}")
    public Notice getNoticeById(@PathVariable Integer noticeId) {
        return noticeService.getNoticeById(noticeId);
    }
    //    前台使用的接口end

}

