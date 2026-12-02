package com.vibora.app;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface CrowdUpdates extends JpaRepository<CrowdUpdate,Long>{List<CrowdUpdate> findByFestivalIdOrderByReportedAtDesc(Long id);}
