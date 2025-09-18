package com.vaish.gamingclub.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vaish.gamingclub.modal.Recharge;
import com.vaish.gamingclub.repository.RechargeRepository;
import com.vaish.gamingclub.enums.RechargeStatus;

@Service
public class RechargeService {

    Logger logger = LoggerFactory.getLogger(RechargeService.class);

    @Autowired
    private RechargeRepository rechargeRepository;

    // Create new recharge
    public Recharge saveRecharge(Recharge recharge) {
        recharge.setId(null); // ensure new ID
        if (recharge.getCreatedAt() == null) {
            recharge.setCreatedAt(LocalDateTime.now()); // default current dateTime
        }
        if (recharge.getStatus() == null) {
            recharge.setStatus(RechargeStatus.PENDING); // default status if needed
        }
        return rechargeRepository.save(recharge);
    }

    // Get all recharges
    public List<Recharge> getAllRecharges() {
        logger.info("Retrieving all recharges");
        return rechargeRepository.findAll();
    }

    // Get recharge by ID
    public Recharge getRechargeById(String id) {
        return rechargeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recharge not found with id: " + id));
    }

    // Update recharge
    public Recharge updateRecharge(String id, Recharge recharge) {
        Recharge existingRecharge = rechargeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recharge not found with id: " + id));

        if (recharge.getUserId() != null) {
            existingRecharge.setUserId(recharge.getUserId());
        }
        if (recharge.getGameId() != null) {
            existingRecharge.setGameId(recharge.getGameId());
        }
        if (recharge.getAmount() != 0.0) {
            existingRecharge.setAmount(recharge.getAmount());
        }
        if (recharge.getStatus() != null) {
            existingRecharge.setStatus(recharge.getStatus());
        }
        if (recharge.getCreatedAt() != null) {
            existingRecharge.setCreatedAt(recharge.getCreatedAt());
        }

        return rechargeRepository.save(existingRecharge);
    }

    // Delete recharge
    public boolean deleteRecharge(String id) {
        Optional<Recharge> optionalRecharge = rechargeRepository.findById(id);
        if (optionalRecharge.isEmpty()) {
            return false;
        }
        rechargeRepository.deleteById(id);
        return true;
    }
}
