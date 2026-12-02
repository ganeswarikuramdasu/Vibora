package com.vibora.app;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@Controller
@RequestMapping("/admin")
public class AdminController {
 private final Users users; private final Festivals websites; private final GuestTickets guests; private final Tickets tickets;
 AdminController(Users users,Festivals websites,GuestTickets guests,Tickets tickets){this.users=users;this.websites=websites;this.guests=guests;this.tickets=tickets;}
 private void admin(Authentication a){if(a==null||!a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_SUPER_ADMIN")))throw new ResponseStatusException(HttpStatus.FORBIDDEN);}
 @GetMapping public String index(Model m,Authentication a){admin(a);var accounts=users.findAll();var sites=websites.findAll();m.addAttribute("accounts",accounts);m.addAttribute("sites",sites);m.addAttribute("organizers",accounts.stream().filter(u->"ORGANIZER".equals(u.role)).count());m.addAttribute("attendees",accounts.stream().filter(u->"ATTENDEE".equals(u.role)).count());m.addAttribute("published",sites.stream().filter(s->s.published&&!s.suspended).count());m.addAttribute("registrations",guests.count()+tickets.count());m.addAttribute("me",users.findByEmailIgnoreCase(a.getName()).orElseThrow());return "admin";}
 @PostMapping("/accounts/{id}/suspension") public String account(@PathVariable Long id,@RequestParam boolean suspended,Authentication a,RedirectAttributes r){admin(a);var u=users.findById(id).orElseThrow();if("SUPER_ADMIN".equals(u.role)){r.addFlashAttribute("error","Super Admin accounts cannot be suspended here.");return "redirect:/admin#accounts";}u.suspended=suspended;users.save(u);r.addFlashAttribute("success","Account status updated.");return "redirect:/admin#accounts";}
 @PostMapping("/websites/{id}/suspension") public String site(@PathVariable Long id,@RequestParam boolean suspended,Authentication a,RedirectAttributes r){admin(a);var s=websites.findById(id).orElseThrow();s.suspended=suspended;websites.save(s);r.addFlashAttribute("success","Website moderation status updated.");return "redirect:/admin#websites";}
}
