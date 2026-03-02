package az.market.market3.controller;

import az.market.market3.dto.JwtResponseDTO;
import az.market.market3.dto.LoginDTO;
import az.market.market3.dto.RegisterDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import az.market.market3.service.AuthService;

    @RestController
    @RequestMapping("/auth")
    @RequiredArgsConstructor
    public class AuthController {

        private final AuthService authService;

        @PostMapping("/register")
        public JwtResponseDTO register(@RequestBody RegisterDTO dto) {
            String token = authService.register(dto);
            return JwtResponseDTO.builder().token(token).build();
        }

        @PostMapping("/login")
        public JwtResponseDTO login(@RequestBody LoginDTO dto) {
            String token = authService.login(dto);
            return JwtResponseDTO.builder().token(token).build();
        }
    }


