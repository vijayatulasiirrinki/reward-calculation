package com.rewards.reward_calculation.model;
import java.time.LocalDate;
public class Transaction {
   private Long transactionId;
   private Long customerId;
   private String customerName;
   private double amount;
   private LocalDate transactionDate;
   public Transaction(Long transactionId,
                      Long customerId,
                      String customerName,
                      double amount,
                      LocalDate transactionDate) {
       this.transactionId = transactionId;
       this.customerId = customerId;
       this.customerName = customerName;
       this.amount = amount;
       this.transactionDate = transactionDate;
   }
   public Long getTransactionId() {
       return transactionId;
   }
   public Long getCustomerId() {
       return customerId;
   }
   public String getCustomerName() {
       return customerName;
   }
   public double getAmount() {
       return amount;
   }
   public LocalDate getTransactionDate() {
       return transactionDate;
   }
}