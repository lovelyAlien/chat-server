package com.tmax.wapl.chatserver.dto;

import com.querydsl.core.annotations.QueryProjection;
import com.tmax.wapl.chatserver.domain.message.MessageType;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class MessageWithSenderDto {

    private Long messageId;
    private Long roomId;
    private Long senderId;
    private String senderNickname;
    private String content;
    private MessageType messageType;
    private LocalDateTime sentAt;

    @QueryProjection
    public MessageWithSenderDto(Long messageId, Long roomId, Long senderId,
                               String senderNickname, String content, MessageType messageType, LocalDateTime sentAt) {
        this.messageId = messageId;
        this.roomId = roomId;
        this.senderId = senderId;
        this.senderNickname = senderNickname;
        this.content = content;
        this.messageType = messageType;
        this.sentAt = sentAt;
    }
}
