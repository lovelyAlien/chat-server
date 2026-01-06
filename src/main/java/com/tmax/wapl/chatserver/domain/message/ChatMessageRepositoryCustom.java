package com.tmax.wapl.chatserver.domain.message;

import com.tmax.wapl.chatserver.dto.MessageWithSenderDto;

import java.util.List;

public interface ChatMessageRepositoryCustom {
    List<MessageWithSenderDto> findMessagesWithSender(Long roomId, int limit);
}
