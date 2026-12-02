package com.vibora.app;
import jakarta.persistence.*;
import java.time.*;
@Entity public class Announcement {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@ManyToOne(optional=false) public Festival festival;
public String title;
@Column(length=2000) public String message;
public LocalDateTime createdAt;
public Announcement(){}
}
