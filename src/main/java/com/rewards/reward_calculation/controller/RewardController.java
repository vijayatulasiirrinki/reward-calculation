package com.rewards.reward_calculation.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rewards.reward_calculation.model.RewardResponse;
import com.rewards.reward_calculation.service.RewardService;
@RestController
@RequestMapping("/api/rewards")
public class RewardController {
   @Autowired
   private RewardService rewardService;
   @GetMapping
   public List<RewardResponse> getRewards() {
       return rewardService.calculateRewards();
   }
}