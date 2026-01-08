package com.gwaze.memo.controller;

import com.gwaze.member.dto.MemberCreateRequest;
import com.gwaze.memo.dto.MemoCreateRequest;
import com.gwaze.memo.dto.MemoCreateResponse;
import com.gwaze.memo.dto.MemoGetResponse;
import com.gwaze.memo.service.MemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class MemoController {

    private final MemoService memoService;
    
    // 메모 생성
    @PostMapping("/memos")
    public ResponseEntity<MemoCreateResponse> create(
            @RequestBody MemoCreateRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(memoService.save(request));
    }

    // 메모 단건 조회
    @GetMapping("/memos/{memoId}")
    public ResponseEntity<MemoGetResponse> getOn(
            @PathVariable Long memoId
    ){
        return ResponseEntity.status(HttpStatus.OK).body(memoService.findOne(memoId));
    }

}
