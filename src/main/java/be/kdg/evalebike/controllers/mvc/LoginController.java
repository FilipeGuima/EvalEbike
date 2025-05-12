package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.RedirectService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class LoginController {
    
    private final RedirectService redirectService;

    public LoginController(RedirectService redirectService) {
        this.redirectService = redirectService;
    }

    @GetMapping
    public String login(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return redirectService.redirectBasedOnRole(userDetails);
    }
    
}
