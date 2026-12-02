package com.vibora.app;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface GuestTickets extends JpaRepository<GuestTicket,Long>{long countByActivityId(Long id);List<GuestTicket> findByActivityId(Long id);boolean existsByActivityIdAndEmailIgnoreCase(Long id,String email);Optional<GuestTicket> findByCode(String code);}
