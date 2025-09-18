package com.vaish.gamingclub.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.vaish.gamingclub.modal.Member;

@Repository
public interface MemberRepository extends MongoRepository<Member, String> {

    
} 