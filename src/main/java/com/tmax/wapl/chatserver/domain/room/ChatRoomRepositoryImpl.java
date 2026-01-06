package com.tmax.wapl.chatserver.domain.room;

import com.querydsl.jpa.impl.JPAQueryFactory;
import com.tmax.wapl.chatserver.dto.QRoomDetailDto_ParticipantDto;
import com.tmax.wapl.chatserver.dto.QRoomWithCountDto;
import com.tmax.wapl.chatserver.dto.RoomDetailDto;
import com.tmax.wapl.chatserver.dto.RoomWithCountDto;
import lombok.RequiredArgsConstructor;

import java.util.List;

import static com.tmax.wapl.chatserver.domain.room.QChatRoom.chatRoom;
import static com.tmax.wapl.chatserver.domain.room.QChatRoomParticipant.chatRoomParticipant;
import static com.tmax.wapl.chatserver.domain.user.QUser.user;

@RequiredArgsConstructor
public class ChatRoomRepositoryImpl implements ChatRoomRepositoryCustom {
    private final JPAQueryFactory queryFactory;

    @Override
    public List<RoomWithCountDto> findAllWithParticipantCount() {
        return queryFactory
                .select(new QRoomWithCountDto(
                        chatRoom.id,
                        chatRoom.name,
                        chatRoom.type,
                        chatRoom.maxParticipants,
                        chatRoom.createdAt,
                        chatRoomParticipant.count().intValue()
                ))
                .from(chatRoom)
                .leftJoin(chatRoomParticipant).on(chatRoomParticipant.roomId.eq(chatRoom.id))
                .groupBy(chatRoom.id, chatRoom.name, chatRoom.type, chatRoom.maxParticipants, chatRoom.createdAt)
                .fetch();
    }

    @Override
    public List<RoomWithCountDto> findMyRooms(Long userId) {
        return queryFactory
                .select(new QRoomWithCountDto(
                        chatRoom.id,
                        chatRoom.name,
                        chatRoom.type,
                        chatRoom.maxParticipants,
                        chatRoom.createdAt,
                        chatRoomParticipant.count().intValue()
                ))
                .from(chatRoom)
                .innerJoin(chatRoomParticipant).on(chatRoomParticipant.roomId.eq(chatRoom.id))
                .where(chatRoomParticipant.userId.eq(userId))
                .groupBy(chatRoom.id, chatRoom.name, chatRoom.type, chatRoom.maxParticipants, chatRoom.createdAt)
                .fetch();
    }

    @Override
    public RoomDetailDto findDetailById(Long roomId) {
        // Step 1: Get room basic info
        ChatRoom room = queryFactory
                .selectFrom(chatRoom)
                .where(chatRoom.id.eq(roomId))
                .fetchOne();

        if (room == null) {
            return null;
        }

        // Step 2: Get participants
        List<RoomDetailDto.ParticipantDto> participants = queryFactory
                .select(new QRoomDetailDto_ParticipantDto(
                        user.id,
                        user.username,
                        user.nickname,
                        chatRoomParticipant.joinedAt
                ))
                .from(chatRoomParticipant)
                .innerJoin(user).on(chatRoomParticipant.userId.eq(user.id))
                .where(chatRoomParticipant.roomId.eq(roomId))
                .fetch();

        return new RoomDetailDto(
                room.getId(),
                room.getName(),
                room.getType(),
                room.getMaxParticipants(),
                room.getCreatedAt(),
                participants
        );
    }
}
