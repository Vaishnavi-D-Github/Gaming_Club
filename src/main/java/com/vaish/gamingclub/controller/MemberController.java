package com.vaish.gamingclub.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.vaish.gamingclub.exceptions.IdNotPresentException;
import com.vaish.gamingclub.modal.Member;
import com.vaish.gamingclub.repository.MemberRepository;
import com.vaish.gamingclub.services.MemberService;

@RestController
@RequestMapping("/members")
@CrossOrigin("*")
public class MemberController {

    @Autowired
    private MemberService memberService;

    // Add new member
    @PostMapping("/add")
    public Member create(@RequestBody Member member) {
        return memberService.saveMember(member);
    }

    // Get all members
    @GetMapping("/all")
    public List<Member> findAll() {
        return memberService.getAllMembers();
    }

    // Get member by ID
    @GetMapping("/{id}")
    public Member findById(@PathVariable String id) {
        return memberService.getMemberById(id);
    }

    // Update member by ID
    @PutMapping("/edit/{id}")
    public Member update(@RequestBody Member member, @PathVariable String id) {
        return memberService.updateMember(id, member);
    }

    // Delete member by ID
    @DeleteMapping("/delete/{id}")
    public boolean delete(@PathVariable String id) {
        return memberService.deleteMember(id);
    }
}