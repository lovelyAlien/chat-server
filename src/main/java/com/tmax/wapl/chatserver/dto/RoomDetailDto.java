package com.tmax.wapl.chatserver.dto;

import com.querydsl.core.annotations.QueryProjection;
import com.tmax.wapl.chatserver.domain.room.RoomType;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@NoArgsConstructor
public class RoomDetailDto {

    private Long roomId;
    private String name;
    private RoomType type;
    private Integer maxParticipants;
    private LocalDateTime createdAt;
    private List<ParticipantDto> participants;

    @QueryProjection
    public RoomDetailDto(Long roomId, String name, RoomType type,
                        Integer maxParticipants, LocalDateTime createdAt, List<ParticipantDto> participants) {
        this.roomId = roomId;
        this.name = name;
        this.type = type;
        this.maxParticipants = maxParticipants;
        this.createdAt = createdAt;
        this.participants = participants;
    }

    @Getter
    @NoArgsConstructor
    public static class ParticipantDto {
        private Long userId;
        private String username;
        private String nickname;
        private LocalDateTime joinedAt;

        @QueryProjection
        public ParticipantDto(Long userId, String username, String nickname, LocalDateTime joinedAt) {
            this.userId = userId;
            this.username = username;
            this.nickname = nickname;
            this.joinedAt = joinedAt;
        }
    }
}
