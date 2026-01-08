package com.gwaze.member.service;

import com.gwaze.member.dto.MemberCreateRequest;
import com.gwaze.member.dto.MemberCreateResponse;
import com.gwaze.member.dto.MemberGetResponse;
import com.gwaze.member.entity.Member;
import com.gwaze.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    // 서비스 -entity-> 레포지토리 -> DB
    // 맴버 생성 기능
    @Transactional
    // 응답 save(요청) : 요청을 받아 맴버를 생성하고 저장한 뒤 생성 결과를 응답으로 반환(name 요청, 해당하는 id값 + name 응답)
    public MemberCreateResponse save(MemberCreateRequest request) {
        Member member = new Member(request.getName());
        Member savedMember = memberRepository.save(member);
        return new MemberCreateResponse(savedMember.getId(), savedMember.getName());
    }

    // 전체 조회 기능 finaAll : 있으면 상태 코드 200 OK 생성
    @Transactional(readOnly = true)
    // 전체 맴버 응답 dto 목록 형태로 값을 뽑고 싶다 = return도 마찬가지
    public List<MemberGetResponse> findAll() {
        // 레포지토리로 DB 조회한 값을 List<Member> 타입으로 반환(엔티티)
        List<Member> members = memberRepository.findAll();
        List<MemberGetResponse> dtos = new ArrayList<>(); // 반환타입 설정

        // DB에서 조회한 members에 들어있는 Member(List<Member> 타입)들을 member에 하나씩 저장하여 member라는 변수로 처리
        for (Member member : members) {
            // 엔티티의 필요한 값(id, name)만 추출
            MemberGetResponse dto = new MemberGetResponse(member.getId(), member.getName());
            // 반환된 dto를 dtos로 저장(dtos = List<조회응답> 타입)
            dtos.add(dto);
        }
        return dtos;
    }
    
    // 단건 조회 기능
    @Transactional(readOnly = true)
    // memberId로 조회하여 해당하는 값을 출력
    public MemberGetResponse findOne(Long memberId) {
        // 자바 스프링의 신비로운 기능 : findBy__()는 ()를 찾아줌
        Member member = memberRepository.findById(memberId).orElseThrow(
                // 클라이언트 아님. 서버에서만 확인 가능
                () -> new IllegalArgumentException("존재하지 않는 맴버")
        );
        return new MemberGetResponse(member.getId(), member.getName());
    }
}
