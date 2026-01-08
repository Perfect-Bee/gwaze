package com.gwaze.memo.dto;

import lombok.Getter;

@Getter
public class MemoCreateRequest {
    private String text;
    // 어느 맴버의 메모인지 필요하기에 맴버를 특정지을 id가 필요함
    private Long memberId;
}

