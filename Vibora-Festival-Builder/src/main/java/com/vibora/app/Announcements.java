package com.vibora.app;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface Announcements extends JpaRepository<Announcement,Long>{List<Announcement> findByFestivalIdOrderByCreatedAtDesc(Long id);}
