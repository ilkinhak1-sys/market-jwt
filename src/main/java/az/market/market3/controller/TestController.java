package az.market.market3.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

    @RestController
    public class TestController {

        @GetMapping("/admin/dashboard")
        @PreAuthorize("hasRole('ADMIN')")
        public String adminDashboard() {
            return "Admin dashboard";
        }

        @GetMapping("/profile/me")
        @PreAuthorize("hasAnyRole('USER','ADMIN')")
        public String userProfile() {
            return "User profile";
        }
    }

