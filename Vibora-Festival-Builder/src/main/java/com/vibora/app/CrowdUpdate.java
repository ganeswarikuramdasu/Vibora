package com.vibora.app;
import jakarta.persistence.*;
import java.time.*;
@Entity public class CrowdUpdate {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@ManyToOne(optional=false) public Festival festival;
public String zone; public String level; public String advice;
public LocalDateTime reportedAt=LocalDateTime.now();
public CrowdUpdate(){}
}
