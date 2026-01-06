package com.tmax.wapl.chatserver.service;

import com.tmax.wapl.chatserver.domain.message.ChatMessage;
import com.tmax.wapl.chatserver.domain.message.ChatMessageRepository;
import com.tmax.wapl.chatserver.domain.message.MessageType;
import com.tmax.wapl.chatserver.domain.room.ChatRoomRepository;
import com.tmax.wapl.chatserver.domain.user.UserRepository;
import com.tmax.wapl.chatserver.dto.MessageWithSenderDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatMessageService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;

    @Transactional
    public ChatMessage sendMessage(Long roomId, Long senderId, String content, MessageType messageType) {
        // Verify room exists
        chatRoomRepository.findById(roomId)
                .orElseThrow(() -> new EntityNotFoundException("Room not found: " + roomId));

        // Verify sender exists
        userRepository.findById(senderId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + senderId));

        ChatMessage message = ChatMessage.builder()
                .roomId(roomId)
                .senderId(senderId)
                .content(content)
                .messageType(messageType)
                .build();

        ChatMessage savedMessage = chatMessageRepository.save(message);
        log.info("Message sent: id={}, roomId={}, senderId={}, type={}",
                savedMessage.getId(), roomId, senderId, messageType);
        return savedMessage;
    }

    @Transactional(readOnly = true)
    public List<MessageWithSenderDto> getRecentMessages(Long roomId, int limit) {
        return chatMessageRepository.findMessagesWithSender(roomId, limit);
    }

    @Transactional(readOnly = true)
    public List<ChatMessage> getAllMessagesByRoom(Long roomId) {
        return chatMessageRepository.findByRoomIdOrderBySentAtDesc(roomId);
    }
}
