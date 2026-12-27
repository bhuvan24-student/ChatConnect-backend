package com.chatconnect.Service;

import com.chatconnect.Users.Messages;
import com.chatconnect.Users.User;
import com.chatconnect.repository.MessageRepo;
import com.chatconnect.repository.UserRepo;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.nio.file.AccessDeniedException;

@Service
public class MessageService {
    UserRepo userrepo;
    MessageRepo messageRepo;
    public MessageService(UserRepo userrep,MessageRepo messageRep){
        userrepo=userrep;
        messageRepo=messageRep;
    }
    public Messages sendmessage(Long receiverid,String content,String email) throws AccessDeniedException {
            if (email == null || email.isBlank()) {
                throw new AccessDeniedException("User is not authenticated");
            }
            if (receiverid == null || receiverid <= 0) {
                throw new IllegalArgumentException("Invalid receiver ID");
            }
            if (content == null || content.isBlank() || content.length() > 255) {
                throw new IllegalArgumentException("Invalid message content");
            }
            User sender = userrepo.findByEmail(email).orElseThrow();
            User receiver = userrepo.findById(receiverid).orElseThrow();
            Messages messages = new Messages();
            messages.setContent(content);
            messages.setReceiver(receiver);
            messages.setSender(sender);
            return messageRepo.save(messages);
        }
    }
}
