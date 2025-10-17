package com.animalrescue.controller;


import com.animalrescue.entity.Chat;
import com.animalrescue.dto.MsgVO;
import com.animalrescue.mapper.ChatMapper;
import com.animalrescue.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  在线咨询
 * </p>
 *
 * @since 2025-02-20
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    ChatMapper chatMapper;
    @Autowired
    ChatService chatService;

    /**
     * 获取聊天列表
     * @return
     */
    @GetMapping("/getAllChat")
    public List<Chat> getAllChat() {
        return chatMapper.selectList(null);
    }

    /**
     * 添加聊天信息
     * @param msg
     */
    @PostMapping("/addChat")
    public void addChat(@RequestBody MsgVO msg) {
        chatService.addChat(msg);
    }

}

