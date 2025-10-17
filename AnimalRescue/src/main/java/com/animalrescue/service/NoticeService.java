package com.animalrescue.service;

import com.animalrescue.entity.Notice;
import com.animalrescue.mapper.NoticeMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-02-20
 */
@Service
public class NoticeService{

    @Autowired
    NoticeMapper noticeMapper;

    public Page<Notice> addNotice(Notice notice) {
        notice.setPublishTime(new Date());
        noticeMapper.insert(notice);
        Page<Notice> noticePage = new Page<>(1 , 5);
        return noticeMapper.selectPage(noticePage , null);
    }

    public void updateNotice(Notice notice) {
        notice.setPublishTime(new Date());
        noticeMapper.updateById(notice);
    }

    public Page<Notice> getAllNotice(Integer currentPage, Integer pageSize) {
        Page<Notice> noticePage = new Page<>(currentPage , pageSize);
        return noticeMapper.selectPage(noticePage , null);
    }

    public Page<Notice> deleteNotice(Integer noticeId) {
        noticeMapper.deleteById(noticeId);
        Page<Notice> noticePage = new Page<>(1 , 5);
        return noticeMapper.selectPage(noticePage , null);
    }

    public Page<Notice> searchNotice(String title) {
        QueryWrapper<Notice> w = new QueryWrapper<>();
        w.like("title" , title);
        Page<Notice> noticePage = new Page<>(1 , 5);
        return noticeMapper.selectPage(noticePage , w);
    }

    public List<Notice> getNoticeList() {
        return noticeMapper.selectList(null);
    }

    public Notice getNoticeById(Integer noticeId) {
        return noticeMapper.selectById(noticeId);
    }

}
