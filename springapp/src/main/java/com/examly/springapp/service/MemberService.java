package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import org.springframework.data.domain.Page;
import java.util.List;

public interface MemberService {
    Member createMember(Member member);
    Member getMemberById(Long id);
    Member updateMember(Long id, Member member);
    void deleteMember(Long id);
    List<Member> getAllMembers();
    List<Member> getMembersPaginated(int page, int size);
}
