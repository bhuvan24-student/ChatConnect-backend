package com.chatconnect.Controllers;

import com.chatconnect.DTO.MessageRequestDTO;
import com.chatconnect.DTO.MessageResponseDTO;
import com.chatconnect.Service.MessageService;
import com.chatconnect.Users.Messages;
import com.chatconnect.repository.MessageRepo;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import java.nio.file.AccessDeniedException;
import java.security.Principal;

@Controller
public class WebSocketController {
    MessageService messageService;
    SimpMessagingTemplate simpMessagingTemplate;
    public WebSocketController(MessageService messageService,SimpMessagingTemplate simpmessage){
        this.messageService=messageService;
        this.simpMessagingTemplate=simpmessage;
    }
    @MessageMapping("/chat")
    public void sendMessage(MessageRequestDTO messagedto, Principal principal) throws AccessDeniedException {
            String email=principal.getName();
            Long id=messagedto.getReceiverid();
            String content= messagedto.getContent();
           Messages sentmessage= messageService.sendmessage(id,content,email);
        MessageResponseDTO response = new MessageResponseDTO();
        response.setId(sentmessage.getId());
        response.setSenderId(sentmessage.getSender().getId());
        response.setRecieverid(sentmessage.getReceiver().getId());
        response.setContent(sentmessage.getContent());
        response.setTime(sentmessage.getTimestamp());
        simpMessagingTemplate.convertAndSendToUser(sentmessage.getReceiver().getEmail(),
                "/queue/messages", response
        );
    }
}
