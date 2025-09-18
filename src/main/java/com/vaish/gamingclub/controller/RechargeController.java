package com.vaish.gamingclub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vaish.gamingclub.modal.Recharge;
import com.vaish.gamingclub.services.RechargeService;

@RestController
@RequestMapping("/api/recharges")
@CrossOrigin(origins = "http://localhost:3000") // Replace with your frontend URL
public class RechargeController {

    @Autowired
    private RechargeService rechargeService;

    // Create a new recharge
    @PostMapping
    public ResponseEntity<Recharge> createRecharge(@RequestBody Recharge recharge) {
        Recharge savedRecharge = rechargeService.saveRecharge(recharge);
        return ResponseEntity.ok(savedRecharge);
    }

    // Get all recharges
    @GetMapping
    public ResponseEntity<List<Recharge>> getAllRecharges() {
        List<Recharge> recharges = rechargeService.getAllRecharges();
        return ResponseEntity.ok(recharges);
    }

    // Get recharge by ID
    @GetMapping("/{id}")
    public ResponseEntity<Recharge> getRechargeById(@PathVariable String id) {
        Recharge recharge = rechargeService.getRechargeById(id);
        return ResponseEntity.ok(recharge);
    }

    // Update a recharge
    @PutMapping("/{id}")
    public ResponseEntity<Recharge> updateRecharge(@PathVariable String id, @RequestBody Recharge recharge) {
        Recharge updatedRecharge = rechargeService.updateRecharge(id, recharge);
        return ResponseEntity.ok(updatedRecharge);
    }

    // Delete a recharge
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRecharge(@PathVariable String id) {
        boolean deleted = rechargeService.deleteRecharge(id);
        if (deleted) {
            return ResponseEntity.ok("Recharge deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Recharge not found");
        }
    }
}
