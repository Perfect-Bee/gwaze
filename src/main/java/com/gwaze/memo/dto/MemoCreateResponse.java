package com.gwaze.memo.dto;

import lombok.Getter;

@Getter
public class MemoCreateResponse {
    private Long id;
    private String text;

    public MemoCreateResponse(Long id, String text) {
        this.id = id;
        this.text = text;
    }
}
