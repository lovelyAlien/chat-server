package com.tmax.wapl.chatserver.service;

import com.tmax.wapl.chatserver.domain.room.ChatRoom;
import com.tmax.wapl.chatserver.domain.room.ChatRoomParticipant;
import com.tmax.wapl.chatserver.domain.room.ChatRoomParticipantRepository;
import com.tmax.wapl.chatserver.domain.room.ChatRoomRepository;
import com.tmax.wapl.chatserver.domain.room.RoomType;
import com.tmax.wapl.chatserver.domain.user.UserRepository;
import com.tmax.wapl.chatserver.dto.RoomDetailDto;
import com.tmax.wapl.chatserver.dto.RoomWithCountDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatRoomService {

    private final ChatRoomRepository chatRoomRepository;
    private final ChatRoomParticipantRepository participantRepository;
    private final UserRepository userRepository;

    @Transactional
    public ChatRoom createRoom(String name, RoomType type, Integer maxParticipants, Long createdBy) {
        // Verify creator exists
        userRepository.findById(createdBy)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + createdBy));

        ChatRoom room = ChatRoom.builder()
                .name(name)
                .type(type)
                .maxParticipants(maxParticipants)
                .createdBy(createdBy)
                .build();

        ChatRoom savedRoom = chatRoomRepository.save(room);
        log.info("ChatRoom created: id={}, name={}, type={}, createdBy={}",
                savedRoom.getId(), savedRoom.getName(), savedRoom.getType(), createdBy);
        return savedRoom;
    }

    @Transactional
    public void joinRoom(Long roomId, Long userId) {
        // Verify room exists
        ChatRoom room = chatRoomRepository.findById(roomId)
                .orElseThrow(() -> new EntityNotFoundException("Room not found: " + roomId));

        // Verify user exists
        userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + userId));

        // Check for duplicate participation
        Optional<ChatRoomParticipant> existing = participantRepository.findByRoomIdAndUserId(roomId, userId);
        if (existing.isPresent()) {
            throw new IllegalStateException("User already joined the room: userId=" + userId + ", roomId=" + roomId);
        }

        // Check room capacity
        if (room.getMaxParticipants() != null) {
            long currentCount = participantRepository.countByRoomId(roomId);
            if (currentCount >= room.getMaxParticipants()) {
                throw new IllegalStateException("Room is full: roomId=" + roomId + ", max=" + room.getMaxParticipants());
            }
        }

        ChatRoomParticipant participant = ChatRoomParticipant.builder()
                .roomId(roomId)
                .userId(userId)
                .build();

        participantRepository.save(participant);
        log.info("User joined room: userId={}, roomId={}", userId, roomId);
    }

    @Transactional(readOnly = true)
    public List<RoomWithCountDto> getAllRooms() {
        return chatRoomRepository.findAllWithParticipantCount();
    }

    @Transactional(readOnly = true)
    public List<RoomWithCountDto> getMyRooms(Long userId) {
        return chatRoomRepository.findMyRooms(userId);
    }

    @Transactional(readOnly = true)
    public RoomDetailDto getRoomDetail(Long roomId) {
        RoomDetailDto detail = chatRoomRepository.findDetailById(roomId);
        if (detail == null) {
            throw new EntityNotFoundException("Room not found: " + roomId);
        }
        return detail;
    }
}
