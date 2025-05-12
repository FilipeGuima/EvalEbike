package be.kdg.evalebike.services;

import be.kdg.evalebike.security.UserDetailsImpl;
import org.springframework.stereotype.Service;

@Service
public class RedirectService {

    public String redirectBasedOnRole(UserDetailsImpl userDetails) {
        if (userDetails == null) return "login";

        return switch (userDetails.getRole()) {
            case ADMIN -> "redirect:/admin";
            case TECHNICIAN -> "redirect:/technician";
            case USER -> "redirect:/customer";
            case WORKSHOP_OWNER -> "redirect:/workshopowner";
            default -> "login";
        };
    }
    
}
