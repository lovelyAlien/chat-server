package com.tmax.wapl.chatserver.domain.message;

import com.querydsl.jpa.impl.JPAQueryFactory;
import com.tmax.wapl.chatserver.dto.MessageWithSenderDto;
import com.tmax.wapl.chatserver.dto.QMessageWithSenderDto;
import lombok.RequiredArgsConstructor;

import java.util.List;

import static com.tmax.wapl.chatserver.domain.message.QChatMessage.chatMessage;
import static com.tmax.wapl.chatserver.domain.user.QUser.user;

@RequiredArgsConstructor
public class ChatMessageRepositoryImpl implements ChatMessageRepositoryCustom {
    private final JPAQueryFactory queryFactory;

    @Override
    public List<MessageWithSenderDto> findMessagesWithSender(Long roomId, int limit) {
        return queryFactory
                .select(new QMessageWithSenderDto(
                        chatMessage.id,
                        chatMessage.roomId,
                        chatMessage.senderId,
                        user.nickname,
                        chatMessage.content,
                        chatMessage.messageType,
                        chatMessage.sentAt
                ))
                .from(chatMessage)
                .leftJoin(user).on(chatMessage.senderId.eq(user.id))
                .where(chatMessage.roomId.eq(roomId))
                .orderBy(chatMessage.sentAt.desc())
                .limit(limit)
                .fetch();
    }
}
