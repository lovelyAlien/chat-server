package com.tmax.wapl.chatserver.domain.message;

public enum MessageType {
    TEXT,    // 일반 텍스트
    IMAGE,   // 이미지 (URL)
    SYSTEM   // 시스템 메시지 (입장/퇴장)
}
