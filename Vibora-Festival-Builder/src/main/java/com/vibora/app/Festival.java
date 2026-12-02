package com.vibora.app;
import jakarta.persistence.*;
import java.time.*;
@Entity public class Festival {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@Column(nullable=false) public String title;
@Column(length=4000) public String description;
public String city; public String venue; public String category; public String coverUrl;
@Column(unique=true) public String slug;
public String templateKey="carnival";
public String accentColor="#E63925";
public String organizerBrand;
@Column(length=12000) public String builderConfig;
public String accessMode="PUBLIC"; // PUBLIC, REGISTRATION, PRIVATE
public boolean suspended=false;
public LocalDate date; public int capacity; public boolean published;
@ManyToOne(optional=false) public UserAccount organizer;
public Festival(){}
}
