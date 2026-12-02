package com.vibora.app;
import jakarta.persistence.*;
@Entity @Table(name="accounts") public class UserAccount {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@Column(nullable=false,unique=true) public String email;
@Column(nullable=false) public String password;
@Column(nullable=false) public String name;
@Column(nullable=false) public String role;
public boolean suspended=false;
public UserAccount(){} public UserAccount(String n,String e,String p,String r){name=n;email=e;password=p;role=r;}
}
