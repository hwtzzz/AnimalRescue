package com.animalrescue.service;

import com.animalrescue.entity.Chat;
import com.animalrescue.dto.MsgVO;
import com.animalrescue.mapper.ChatMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-02-20
 */
@Service
public class ChatService{

    @Autowired
    ChatMapper chatMapper;


    public void addChat(MsgVO msg) {
        Chat chat = new Chat();
        BeanUtils.copyProperties(msg , chat);
        chat.setMessageTime(new Date());
        chatMapper.insert(chat);
    }

}
