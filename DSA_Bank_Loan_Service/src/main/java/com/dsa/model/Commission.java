package com.dsa.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="commissions")
public class Commission {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
 private Integer applicationId; private Integer agentId; private double amount; private String paymentStatus="PENDING"; private LocalDate createdOn=LocalDate.now();
 public Commission() {}
 public Integer getId(){return id;} public void setId(Integer v){id=v;}
 public Integer getApplicationId(){return applicationId;} public void setApplicationId(Integer v){applicationId=v;}
 public Integer getAgentId(){return agentId;} public void setAgentId(Integer v){agentId=v;}
 public double getAmount(){return amount;} public void setAmount(double v){amount=v;}
 public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
 public LocalDate getCreatedOn(){return createdOn;} public void setCreatedOn(LocalDate v){createdOn=v;}
}
