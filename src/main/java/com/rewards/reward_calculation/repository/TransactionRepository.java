package com.rewards.reward_calculation.repository;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.rewards.reward_calculation.model.Transaction;
@Repository
public class TransactionRepository {
   public List<Transaction> getTransactions() {
       return Arrays.asList(
               new Transaction(
                       1L,
                       101L,
                       "Tulasi",
                       120,
                       LocalDate.of(2026, 3, 10)
               ),
               new Transaction(
                       2L,
                       101L,
                       "Tulasi",
                       75,
                       LocalDate.of(2026, 3, 15)
               ),
               new Transaction(
                       3L,
                       102L,
                       "Vijaya",
                       200,
                       LocalDate.of(2026, 4, 12)
               ),
                new Transaction(
                       3L,
                       102L,
                       "Vijaya",
                       300,
                       LocalDate.of(2026, 5, 14)
               )
       );
   }
}