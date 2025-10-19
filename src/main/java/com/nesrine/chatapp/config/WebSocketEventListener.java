package com.nesrine.chatapp.config;

import com.nesrine.chatapp.entity.Message;
import com.nesrine.chatapp.repository.MessageRepository;
import com.nesrine.chatapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.web.socket.messaging.SessionConnectedEvent;

import java.util.Objects;

@Configuration
@RequiredArgsConstructor
public class WebSocketEventListener {

    private final UserService userService;
    private final SimpMessageSendingOperations messagingTemplate;

    @EventListener
    public void handleWebSocketDisconnetListner(SessionConnectedEvent event) {
        var headerAccesosr = StompHeaderAccessor.wrap(event.getMessage());
        var userName = Objects.requireNonNull(headerAccesosr.getSessionAttributes()).get("userName").toString();
        if(Objects.nonNull(userName))
        {
            var user = userService.findByUsername(userName);
            userService.setUserOffline(user);

            var leavMessage = new Message();
            leavMessage.setType(Message.MessageType.LEAVE);
            leavMessage.setSender(user);

            messagingTemplate.convertAndSend("/topic/leave", leavMessage);
        }

    }


}
