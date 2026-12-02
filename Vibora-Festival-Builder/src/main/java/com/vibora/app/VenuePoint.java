package com.vibora.app;
import jakarta.persistence.*;
@Entity public class VenuePoint {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@ManyToOne(optional=false) public Festival festival;
@Column(nullable=false) public String name;
public String type; public String mapUrl; public String notes;
public VenuePoint(){}
}
