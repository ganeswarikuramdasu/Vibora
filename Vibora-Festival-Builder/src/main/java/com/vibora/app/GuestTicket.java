package com.vibora.app;
import jakarta.persistence.*;
import java.time.*;
@Entity @Table(name="guest_tickets", uniqueConstraints=@UniqueConstraint(columnNames={"activity_id","email"}))
public class GuestTicket {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(optional=false) public Activity activity;
 @Column(nullable=false) public String name;
 @Column(nullable=false) public String email;
 @Column(nullable=false,unique=true) public String code;
 public LocalDateTime issuedAt;
 public LocalDateTime checkedInAt;
 public GuestTicket(){}
}
