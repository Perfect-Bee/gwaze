package com.gwaze.memo.entity;

import com.gwaze.member.entity.Member;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "memos")
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class Memo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;

    // 맴버와 메모 엔티티가 서로 관계 있음
    // 그 중 맴버가 메모 보다 더 상위 개념 : member와 memo의 연관관계 주인은 member
    // FK가 null이 아님
    // 단방향(ManyToOne)_LAZY
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    // DB에서 id는 만들어주지만, String text와 Member member은 안만들어주니 생성자 필요
    public Memo(String text, Member member) {
        this.text = text;
        this.member = member;
    }
}
