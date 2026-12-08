package com.dsa.model;
import jakarta.persistence.*;
@Entity @Table(name="loan_products")
public class LoanProduct {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
 private String name; private String category; private double interestRate; private int tenureMonths; private double minAmount; private double maxAmount;
 public LoanProduct() {}
 public Integer getId(){return id;} public void setId(Integer v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public double getInterestRate(){return interestRate;} public void setInterestRate(double v){interestRate=v;}
 public int getTenureMonths(){return tenureMonths;} public void setTenureMonths(int v){tenureMonths=v;}
 public double getMinAmount(){return minAmount;} public void setMinAmount(double v){minAmount=v;}
 public double getMaxAmount(){return maxAmount;} public void setMaxAmount(double v){maxAmount=v;}
}
