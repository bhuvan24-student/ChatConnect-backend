package com.chatconnect.repository;

import com.chatconnect.Users.Messages;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepo extends JpaRepository<Messages,Long>{
    
}
