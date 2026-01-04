package com.tmax.wapl.chatserver.domain.message;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long>, ChatMessageRepositoryCustom {
    List<ChatMessage> findByRoomIdOrderBySentAtDesc(Long roomId);
}
