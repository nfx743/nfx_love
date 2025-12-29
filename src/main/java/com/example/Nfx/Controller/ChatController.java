package com.example.Nfx.Controller;

import com.example.Nfx.Repository.MessageRepository;
import com.example.Nfx.entity.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/private-message")
    public void privateMessage(Message message) {

        // Save to DB
        messageRepository.save(message);

        // Send to RECEIVER only
        messagingTemplate.convertAndSend(
                "/topic/chat/" + message.getReceiverLoveId(),
                message
        );

        // Send to SENDER also (for sync)
        messagingTemplate.convertAndSend(
                "/topic/chat/" + message.getSenderLoveId(),
                message
        );
    }
}