package com.tmax.wapl.chatserver.dto;

import com.querydsl.core.annotations.QueryProjection;
import com.tmax.wapl.chatserver.domain.room.RoomType;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class RoomWithCountDto {

    private Long roomId;
    private String name;
    private RoomType type;
    private Integer maxParticipants;
    private LocalDateTime createdAt;
    private Integer participantCount;

    @QueryProjection
    public RoomWithCountDto(Long roomId, String name, RoomType type,
                           Integer maxParticipants, LocalDateTime createdAt, Integer participantCount) {
        this.roomId = roomId;
        this.name = name;
        this.type = type;
        this.maxParticipants = maxParticipants;
        this.createdAt = createdAt;
        this.participantCount = participantCount;
    }
}
