package be.kdg.evalebike.controllers.mvc;


import be.kdg.evalebike.controllers.mvc.viewmodels.NewUserViewModel;
import be.kdg.evalebike.services.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/register")
public class RegisterController {
    private static final Logger log = LoggerFactory.getLogger(RegisterController.class);
    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String register(Model model) {
        model.addAttribute("newUserViewModel", new NewUserViewModel());
        return "register";
    }

    @PostMapping
    public String registerNewUser(
            @Valid @ModelAttribute("newUserViewModel") NewUserViewModel userViewModel,
            BindingResult bindingResult,
            HttpServletRequest request,
            Model model) throws ServletException {
        
        if (bindingResult.hasErrors()) {
            return "register";
        }

        if (!userViewModel.isPasswordConfirmed()) {
            model.addAttribute("errorMessage", "Passwords do not match.");
            return "register";
        }

        try {
            userService.addNewUser(
                    userViewModel.getFirstName(),
                    userViewModel.getLastName(),
                    userViewModel.getUsername(),
                    userViewModel.getPassword(),
                    userViewModel.getRole()
            );

            return "waitingForApproval";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register";
        }
    }

}
