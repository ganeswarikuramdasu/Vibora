package com.vibora.app;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface Tickets extends JpaRepository<Ticket,Long>{List<Ticket> findByAttendeeIdOrderByIdDesc(Long id);List<Ticket> findByActivityId(Long id);Optional<Ticket> findByCode(String code);boolean existsByAttendeeIdAndActivityId(Long u,Long a);long countByActivityId(Long id);}
