package com.dsa.model;
import jakarta.persistence.*;
@Entity @Table(name="agents")
public class Agent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
 private String name; @Column(unique=true) private String email; private String password; private String phone; private String city;
 public Agent() {}
 public Integer getId(){return id;} public void setId(Integer id){this.id=id;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
}
