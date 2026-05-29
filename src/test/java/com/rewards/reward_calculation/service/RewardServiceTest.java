package com.rewards.reward_calculation.service;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class RewardServiceTest {
    RewardService rewardService = new RewardService();
    @Test
    void testRewardCalculation() {
        int points = rewardService.calculatePoints(120);
        Assertions.assertEquals(90, points);
    }
    @Test
    void testRewardCalculationBelow50() {
        int points = rewardService.calculatePoints(40);
        Assertions.assertEquals(0, points);
    }
}