package com.vaish.gamingclub.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.vaish.gamingclub.modal.Recharge;

@Repository
public interface RechargeRepository extends MongoRepository<Recharge, String> {
    
    
    List<Recharge> findByMemberId(String memberId);

    List<Recharge> findByMemberIdOrderByDateTimeDesc(String memberId);

    List<Recharge> findByStatus(String status); 
}