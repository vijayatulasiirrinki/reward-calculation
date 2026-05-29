package com.rewards.reward_calculation.service;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rewards.reward_calculation.model.RewardResponse;
import com.rewards.reward_calculation.model.Transaction;
import com.rewards.reward_calculation.repository.TransactionRepository;
@Service
public class RewardService {
   @Autowired
   private TransactionRepository repository;
   public List<RewardResponse> calculateRewards() {
       List<Transaction> transactions = repository.getTransactions();
       Map<Long, List<Transaction>> customerMap = new HashMap<>();
       for (Transaction transaction : transactions) {
           customerMap
                   .computeIfAbsent(
                           transaction.getCustomerId(),
                           k -> new ArrayList<>()
                   )
                   .add(transaction);
       }
       List<RewardResponse> responses = new ArrayList<>();
       for (Map.Entry<Long, List<Transaction>> entry : customerMap.entrySet()) {
           List<Transaction> customerTransactions = entry.getValue();
           Map<String, Integer> monthlyRewards = new HashMap<>();
           int totalRewards = 0;
           for (Transaction transaction : customerTransactions) {
               int points = calculatePoints(transaction.getAmount());
               String month =
                       Month.of(
                               transaction.getTransactionDate()
                                       .getMonthValue()
                       ).name();
               monthlyRewards.put(
                       month,
                       monthlyRewards.getOrDefault(month, 0) + points
               );
               totalRewards += points;
           }
           responses.add(
                   new RewardResponse(
                           customerTransactions.get(0).getCustomerId(),
                           customerTransactions.get(0).getCustomerName(),
                           monthlyRewards,
                           totalRewards
                   )
           );
       }
       return responses;
   }
   public int calculatePoints(double amount) {
       int points = 0;
       if (amount > 100) {
           points += (amount - 100) * 2;
           points += 50;
       } else if (amount > 50) {
           points += (amount - 50);
       }
       return points;
   }
}