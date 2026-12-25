package com.chatconnect.Security.Stomp;

import com.chatconnect.Security.CustomUserDetailsService;
import com.chatconnect.Security.Jwt.JwtService;
import com.chatconnect.Users.User;
import org.jspecify.annotations.Nullable;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class StompAuthInterceptor implements ChannelInterceptor {
    JwtService jwtService;
    CustomUserDetailsService customUserDetailsService;
    StompAuthInterceptor(JwtService jwt,CustomUserDetailsService user){
        this.jwtService=jwt;
        this.customUserDetailsService=user;
    }
    @Override
    public @Nullable Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
        if (accessor != null && accessor.getCommand() == StompCommand.CONNECT) {
            String authHeader= accessor.getFirstNativeHeader("Authorization");
            if(authHeader==null||!authHeader.startsWith("Bearer ")){
                throw new BadCredentialsException("Missing or invalid");
            }
            String token=authHeader.substring(7);
           String email= jwtService.extractemail(token);
            UserDetails user=customUserDetailsService.loadUserByUsername(email);
            boolean validation= jwtService.validatetoken(token);
            if(validation==false){
                throw new BadCredentialsException("Invalid token");
            }
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    user, null, user.getAuthorities());
            accessor.setUser(authentication);
        }
        return message;
    }
}