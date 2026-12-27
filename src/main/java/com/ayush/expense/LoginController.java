package com.ayush.expense;

import java.security.Principal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    
    @GetMapping("/me")
    public String me(Principal principal) {
        if (principal == null) {
            return "";
        }
        return principal.getName();
    }

}
