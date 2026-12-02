package com.vibora.app;
import jakarta.persistence.*;
import java.time.*;
@Entity public class Activity {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@ManyToOne(optional=false) public Festival festival;
public String title; public String location; public LocalDateTime startsAt;
public int capacity; public String streamUrl; public String streamTokenHash;
@Column(length=2000) public String description;
public Activity(){}
}
