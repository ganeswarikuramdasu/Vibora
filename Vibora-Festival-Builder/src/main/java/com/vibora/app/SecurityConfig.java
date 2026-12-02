package com.vibora.app;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration public class SecurityConfig {
@Bean PasswordEncoder encoder(){return new BCryptPasswordEncoder();}
@Bean UserDetailsService userDetailsService(Users users){return username -> {UserAccount u=users.findByEmailIgnoreCase(username).orElseThrow(()->new UsernameNotFoundException("Account not found"));return User.withUsername(u.email).password(u.password).roles(u.role).disabled(u.suspended).build();};}
@Bean SecurityFilterChain filterChain(HttpSecurity http)throws Exception{return http.authorizeHttpRequests(a->a.requestMatchers("/admin/**").hasRole("SUPER_ADMIN").requestMatchers("/organizer/**").hasRole("ORGANIZER").requestMatchers("/","/explore","/templates","/templates/**","/organizers","/about","/events/**","/site/**","/activities/*/register","/activities/*/guest-register","/activities/*/watch","/pass/**","/register","/login","/css/**","/js/**","/images/**","/error").permitAll().anyRequest().authenticated()).formLogin(f->f.loginPage("/login").defaultSuccessUrl("/dashboard",true).permitAll()).logout(l->l.logoutSuccessUrl("/?logout")).build();}
}
