package com.gwaze.member.service;

import com.gwaze.member.dto.MemberCreateRequest;
import com.gwaze.member.dto.MemberCreateResponse;
import com.gwaze.member.entity.Member;
import com.gwaze.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    // 서비스 -entity-> 레포지토리 -> DB
    @Transactional
    // 응답 save(요청) : 요청을 받아 맴버를 생성하고 저장한 뒤 생성 결과를 응답으로 반환(name 요청, 해당하는 id값 + name 응답)
    public MemberCreateResponse save(MemberCreateRequest request) {
        Member member = new Member(request.getName());
        Member savedMember = memberRepository.save(member);
        return new MemberCreateResponse(savedMember.getId(), savedMember.getName());
    }
}
