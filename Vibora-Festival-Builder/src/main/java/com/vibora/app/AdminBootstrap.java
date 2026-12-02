package com.vibora.app;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class AdminBootstrap {
 @Bean ApplicationRunner provisionSuperAdmin(Users users,PasswordEncoder encoder,
  @Value("${vibora.admin.email:}") String email,@Value("${vibora.admin.password:}") String password){
  return args->{if(email.isBlank()||password.isBlank())return;
   if(password.length()<12)throw new IllegalStateException("VIBORA_ADMIN_PASSWORD must have at least 12 characters");
   String normalized=email.trim().toLowerCase(java.util.Locale.ROOT);
   var existing=users.findByEmailIgnoreCase(normalized);
   if(existing.isPresent()){
    if(!"SUPER_ADMIN".equals(existing.get().role))throw new IllegalStateException("Super Admin email is already used by a non-admin account");
    return;
   }
   users.save(new UserAccount("Vibora Super Admin",normalized,encoder.encode(password),"SUPER_ADMIN"));
  };
 }
}
