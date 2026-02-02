package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Override
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }
    
    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }
    
    @Override
    public Member updateMember(Long id, Member member) {
        member.setId(id);
        return memberRepository.save(member);
    }
    
    @Override
    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }
    
    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
    
    @Override
    public List<Member> getMembersPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Member> memberPage = memberRepository.findAll(pageable);
        return memberPage.getContent();
    }
}
