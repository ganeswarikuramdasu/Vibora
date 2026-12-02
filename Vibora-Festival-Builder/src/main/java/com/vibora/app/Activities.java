package com.vibora.app;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface Activities extends JpaRepository<Activity,Long>{List<Activity> findByFestivalIdOrderByStartsAtAsc(Long id);}
