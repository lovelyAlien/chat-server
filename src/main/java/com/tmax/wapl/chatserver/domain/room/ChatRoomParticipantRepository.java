package com.tmax.wapl.chatserver.domain.room;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChatRoomParticipantRepository extends JpaRepository<ChatRoomParticipant, Long> {
    List<ChatRoomParticipant> findByRoomId(Long roomId);
    List<ChatRoomParticipant> findByUserId(Long userId);
    Optional<ChatRoomParticipant> findByRoomIdAndUserId(Long roomId, Long userId);
    long countByRoomId(Long roomId);
}
