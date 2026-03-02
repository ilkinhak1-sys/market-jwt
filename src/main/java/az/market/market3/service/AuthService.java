package az.market.market3.service;

import az.market.market3.dto.LoginDTO;
import az.market.market3.dto.RegisterDTO;


import az.market.market3.entity.Role;
import az.market.market3.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import az.market.market3.repository.UserRepository;
import az.market.market3.security.JwtUtil;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;


    public String register(RegisterDTO dto) {
        User user = User.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword())) // password encode
                .balance(BigDecimal.ZERO)
                .role(Role.USER)
                .build();

        userRepository.save(user);

        return jwtUtil.generateToken(user.getEmail());
    }

    // login
    public String login(LoginDTO dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )
        );

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow();

        return jwtUtil.generateToken(user.getEmail());
    }
}



