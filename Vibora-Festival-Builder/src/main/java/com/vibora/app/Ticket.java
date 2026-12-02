package com.vibora.app;
import jakarta.persistence.*;
import java.time.*;
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"attendee_id","activity_id"})) public class Ticket {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@ManyToOne(optional=false) public UserAccount attendee;
@ManyToOne(optional=false) public Activity activity;
@Column(nullable=false,unique=true) public String code;
public LocalDateTime issuedAt; public LocalDateTime checkedInAt;
public Ticket(){}
}
