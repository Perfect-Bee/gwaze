package com.gwaze.memo.service;

import com.gwaze.member.entity.Member;
import com.gwaze.member.repository.MemberRepository;
import com.gwaze.memo.dto.MemoCreateRequest;
import com.gwaze.memo.dto.MemoCreateResponse;
import com.gwaze.memo.dto.MemoGetResponse;
import com.gwaze.memo.entity.Memo;
import com.gwaze.memo.repository.MemoRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemoService {
    private final MemoRepository memoRepository;
    // 맴버가 필요함
    private final MemberRepository memberRepository;

    @Transactional
    public MemoCreateResponse save(MemoCreateRequest request) {
        // Long memberId = request.getMemberId();
        // memberRepository.findById(memberId);
        Member member = memberRepository.findById(request.getMemberId()).orElseThrow(
                () -> new IllegalStateException("없는 맴버")
        );

        Memo memo = new Memo(request.getText(), member);
        Memo savedMemo = memoRepository.save(memo);
        return new MemoCreateResponse(savedMemo.getId(), savedMemo.getText());
    }
    
    // 단건 조회
    @Transactional(readOnly = true)
    public MemoGetResponse findOne(Long memoId) {
        Memo memo = memoRepository.findById(memoId).orElseThrow(
                () -> new IllegalStateException("메모 없음")
        );
        // 실제 실행하면 메모 후 맴버 들어감 : 이유 : LAZY 써서.
        System.out.println("-----위에서 조회함. 아래는 응답------");
        return  new MemoGetResponse(
                // id와 text는 채울 수 있음
                memo.getId(),
                memo.getText(),
                // 맴버의 것은 memo.java에서 private Member member 정의함
                memo.getMember().getId(),
                memo.getMember().getName()
                // return 위에 Member member = memo.getMember() 해두면 member.getId()로 가능
        );
    }
}
