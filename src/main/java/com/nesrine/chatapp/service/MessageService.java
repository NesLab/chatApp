package com.nesrine.chatapp.service;

import com.nesrine.chatapp.entity.Message;
import com.nesrine.chatapp.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;

    public Message saveMessage(Message message )
    {
        return messageRepository.save(message);
    }

    public List<Message> getAllMessages()
    {
        return messageRepository.findAll();
    }

    public  List<Message> getRecentMessage()
    {
        return messageRepository.findTop50ByOrderByTimestampDesc();
    }
}
