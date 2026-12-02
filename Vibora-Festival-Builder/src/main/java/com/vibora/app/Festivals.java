package com.vibora.app;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface Festivals extends JpaRepository<Festival,Long>{Optional<Festival> findBySlug(String slug);boolean existsBySlug(String slug);List<Festival> findByPublishedTrueOrderByDateAsc();List<Festival> findByOrganizerIdOrderByIdDesc(Long id);}
