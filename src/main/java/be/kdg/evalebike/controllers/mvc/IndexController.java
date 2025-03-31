package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.security.UserDetailsServiceImp;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/")
@Controller
public class IndexController {

    private static final Logger log = LoggerFactory.getLogger(IndexController.class);

    @GetMapping
    public String index() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal().equals("anonymousUser")) {
            return "login";
        }

        var userDetails = (UserDetailsImpl) auth.getPrincipal();
            
//        log.info("userDetails: {}", userDetails.getRole());
        
        if (userDetails.getRole() == null) {
            return "login";
        }

        return switch (userDetails.getRole().toString()) {
            case "ADMIN" -> "/admin/dashboard";
            case "USER" -> "redirect:/customer";
            case "TECHNICIAN" -> "redirect:/technician/viewCustomer";
            default -> "login";
        };
    }
}
