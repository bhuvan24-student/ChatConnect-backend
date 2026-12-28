package com.chatconnect.Controllers;
import com.chatconnect.DTO.MessageRequestDTO;
import com.chatconnect.DTO.MessageResponseDTO;
import com.chatconnect.Service.MessageService;
import com.chatconnect.Service.UserService;
import com.chatconnect.Users.Messages;
import com.chatconnect.Users.User;
import com.chatconnect.repository.MessageRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.nio.file.AccessDeniedException;
import java.security.Principal;

@RestController
@RequestMapping("/message")
public class MessageController {
    MessageRepo messageRepo;
    MessageService messageService;
    UserService userService;
    private MessageController(MessageService message,MessageRepo messageRepo1,UserService userService1){
        this.messageService=message;
        this.messageRepo=messageRepo1;
        this.userService=userService1;
    }

    //To send a message
    @PostMapping("/sendmessage")
    public ResponseEntity<MessageResponseDTO> sendmessage(@RequestBody MessageRequestDTO sender, Principal principal) throws AccessDeniedException {
           Long reciver=sender.getReceiverid();
           String content= sender.getContent();
           if(principal==null){
               throw new AccessDeniedException("User is not authenticated");
           }
           String email= principal.getName();
           Messages sentmessage =messageService.sendmessage(reciver,content,email);
           Long id =sentmessage.getId();
           User senderinfo =sentmessage.getSender();
           Long senderid=senderinfo.getId();
           User reciverinfo=sentmessage.getReceiver();
           Long reciverid=reciverinfo.getId();
           MessageResponseDTO response=new MessageResponseDTO();
           response.setId(id);
           response.setRecieverid(reciverid);
           response.setSenderId(senderid);
           response.setContent(sentmessage.getContent());
           response.setTime(sentmessage.getTimestamp());
           return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
