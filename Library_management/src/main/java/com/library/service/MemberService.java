package com.library.service;

import com.library.model.Member;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Optional<Member> getMemberById(Long id) {
        return memberRepository.findById(id);
    }

    public Member createMember(Member member) {
        if (memberRepository.findByEmail(member.getEmail()).isPresent()) {
            throw new RuntimeException("Member with email " + member.getEmail() + " already exists");
        }
        return memberRepository.save(member);
    }

    public Member updateMember(Long id, Member memberDetails) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));

        if (!member.getEmail().equals(memberDetails.getEmail())) {
            if (memberRepository.findByEmail(memberDetails.getEmail()).isPresent()) {
                throw new RuntimeException("Member with email " + memberDetails.getEmail() + " already exists");
            }
        }

        member.setName(memberDetails.getName());
        member.setEmail(memberDetails.getEmail());
        member.setPhone(memberDetails.getPhone());
        member.setAddress(memberDetails.getAddress());
        member.setMemberType(memberDetails.getMemberType());
        member.setMembershipStatus(memberDetails.getMembershipStatus());

        return memberRepository.save(member);
    }

    public void deleteMember(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
        memberRepository.delete(member);
    }

    public List<Member> searchMembers(String keyword) {
        return memberRepository.searchMembers(keyword);
    }

    public long getTotalMembersCount() {
        return memberRepository.count();
    }

    public long getActiveMembersCount() {
        return memberRepository.countByMembershipStatus("ACTIVE");
    }
}