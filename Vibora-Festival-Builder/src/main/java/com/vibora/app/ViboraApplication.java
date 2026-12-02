package com.vibora.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.vibora.app")
@EntityScan(basePackageClasses = {UserAccount.class, Festival.class, Activity.class, Ticket.class, Announcement.class, GuestTicket.class})
@EnableJpaRepositories(basePackages = "com.vibora.app")
public class ViboraApplication {
    public static void main(String[] args) {
        SpringApplication.run(ViboraApplication.class, args);
    }
}
