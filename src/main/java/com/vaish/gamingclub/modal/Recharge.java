package com.vaish.gamingclub.modal;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.vaish.gamingclub.enums.RechargeStatus;

@Document(collection = "recharges")
public class Recharge {
    @Id
    private String id;
    private String userId;
    private String gameId;
    private double amount;
    private RechargeStatus status;
    private LocalDateTime createdAt;

    public Recharge() {}

    public Recharge(String userId, String gameId, double amount, RechargeStatus status, LocalDateTime createdAt) {
        super();
        this.userId = userId;
        this.gameId = gameId;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getGameId() {
        return gameId;
    }
    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public RechargeStatus getStatus() {
        return status;
    }
    public void setStatus(RechargeStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
