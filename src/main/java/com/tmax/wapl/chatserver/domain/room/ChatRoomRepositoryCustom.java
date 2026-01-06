package com.tmax.wapl.chatserver.domain.room;

import com.tmax.wapl.chatserver.dto.RoomDetailDto;
import com.tmax.wapl.chatserver.dto.RoomWithCountDto;

import java.util.List;

public interface ChatRoomRepositoryCustom {
    List<RoomWithCountDto> findAllWithParticipantCount();
    List<RoomWithCountDto> findMyRooms(Long userId);
    RoomDetailDto findDetailById(Long roomId);
}
