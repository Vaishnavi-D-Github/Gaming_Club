package com.vaishnavi.gameclub.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.vaishnavi.gameclub.modal.Member;

@Repository
public interface MemberRepository extends MongoRepository<Member, String> {

    
} 
