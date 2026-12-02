package com.vibora.app;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface VenuePoints extends JpaRepository<VenuePoint,Long>{List<VenuePoint> findByFestivalIdOrderByIdAsc(Long id);}
