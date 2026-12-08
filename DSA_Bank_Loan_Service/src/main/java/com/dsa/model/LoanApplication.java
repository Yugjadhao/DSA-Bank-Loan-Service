package com.dsa.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="loan_applications")
public class LoanApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
 private String applicantName; private String phone; private String email; private String city;
 private String loanType; private double loanAmount; private String employmentType;
 private String status="PENDING"; private LocalDate appliedOn=LocalDate.now(); private Integer agentId;
 public LoanApplication() {}
 public Integer getId(){return id;} public void setId(Integer v){id=v;}
 public String getApplicantName(){return applicantName;} public void setApplicantName(String v){applicantName=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getLoanType(){return loanType;} public void setLoanType(String v){loanType=v;}
 public double getLoanAmount(){return loanAmount;} public void setLoanAmount(double v){loanAmount=v;}
 public String getEmploymentType(){return employmentType;} public void setEmploymentType(String v){employmentType=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDate getAppliedOn(){return appliedOn;} public void setAppliedOn(LocalDate v){appliedOn=v;}
 public Integer getAgentId(){return agentId;} public void setAgentId(Integer v){agentId=v;}
}
