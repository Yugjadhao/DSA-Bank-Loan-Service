package com.dsa.model;
import jakarta.persistence.*;
@Entity @Table(name="customers")
public class Customer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
 private String name; @Column(unique=true) private String email; private String phone; private String city;
 public Customer() {}
 public Integer getId(){return id;} public void setId(Integer v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
}
