package com.chatconnect.Service;

import com.chatconnect.Users.Messages;
import com.chatconnect.Users.User;
import com.chatconnect.repository.MessageRepo;
import com.chatconnect.repository.UserRepo;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.nio.file.AccessDeniedException;
import java.util.Collections;
import java.util.Optional;

public class MessageService {
    UserRepo userrepo;
    MessageRepo messageRepo;
    public MessageService(UserRepo userrep,MessageRepo messageRep){
        userrepo=userrep;
        messageRepo=messageRep;
    }
    public Messages sendmessage(Long receiverid,String content) throws AccessDeniedException {
        User reciver=userrepo.findById(receiverid).orElseThrow();
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        if(authentication==null||!authentication.isAuthenticated()||authentication instanceof AnonymousAuthenticationToken){
            throw new AccessDeniedException("User is not authenticated");
        }
        String email=authentication.getName();
        User sender=userrepo.findByEmail(email).orElseThrow();
        if(content==null||content.isBlank()||content.length()>255){
            throw new IllegalArgumentException();
        }
        Messages messages=new Messages();
        messages.setContent(content);
        messages.setReceiver(reciver);
        messages.setSender(sender);
        return messageRepo.save(messages);
    }
}
