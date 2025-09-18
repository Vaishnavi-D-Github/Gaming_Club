package com.vaish.gamingclub.services;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vaish.gamingclub.modal.Member;
import com.vaish.gamingclub.repository.MemberRepository;

@Service
public class MemberService {

    Logger logger = LoggerFactory.getLogger(MemberService.class);

    @Autowired
    private MemberRepository memberRepository;

    // Create new member
    public Member saveMember(Member member) {
        member.setId(null); // Ensure new ID is generated
        if (member.getBalance() < 0) {
            member.setBalance(0); // default balance
        }
        return memberRepository.save(member);
    }

    // Get all members
    public List<Member> getAllMembers() {
        logger.info("Retrieving all members");
        return memberRepository.findAll();
    }

    // Get member by ID
    public Member getMemberById(String id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }

    // Update member
    public Member updateMember(String id, Member member) {
        Member existingMember = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));

        if (member.getName() != null) {
            existingMember.setName(member.getName());
        }
        if (member.getPhone() != null) {
            existingMember.setPhone(member.getPhone());
        }
        if (member.getBalance() != 0) { // only update if non-zero
            existingMember.setBalance(member.getBalance());
        }

        return memberRepository.save(existingMember);
    }

    // Delete member
    public boolean deleteMember(String id) {
        Optional<Member> optionalMember = memberRepository.findById(id);
        if (optionalMember.isEmpty()) {
            return false;
        }
        memberRepository.deleteById(id);
        return true;
    }
}
