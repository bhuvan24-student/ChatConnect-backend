package com.chatconnect.Service;

import com.chatconnect.Users.Messages;
import com.chatconnect.Users.User;
import com.chatconnect.repository.UserRepo;

import java.util.Collections;
import java.util.Optional;

public class MessageService {
    UserRepo userrepo;
    public MessageService(UserRepo userrep){
        userrepo=userrep;
    }
    public Messages sendmessage(Long receiverid,String content){
        User reciver= (User) userrepo.findAllById(Collections.singleton(receiverid));
    }
}
