package com.gwaze.member.controller;

import com.gwaze.member.dto.MemberCreateRequest;
import com.gwaze.member.dto.MemberCreateResponse;
import com.gwaze.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MemberController {
    // 컨트롤 -dto-> 서비스 -> 레포지토리
    private final MemberService memberService;

    // 맴버 생성
    @PostMapping("/members")
    // 요청해서 응답 받고, 리턴값을 memberService에서 save()로 받는다.
    // -> 컨트롤에서 서비스로 넘어가기 위해 dto에서 해당 기능 구현
    // request를 받아서 response 반환
    public ResponseEntity<MemberCreateResponse> create(
            @RequestBody MemberCreateRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.save(request));
    }

    // 맴버 전체 조회

    // 맴버 단건 조회

    // 맴버 수정

    // 맴버 삭제
}
