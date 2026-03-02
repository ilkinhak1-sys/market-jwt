package az.market.market3.controller;

import az.market.market3.dto.DTOMapper;
import az.market.market3.dto.UserCreateDTO;
import az.market.market3.dto.UserDTO;
import az.market.market3.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import az.market.market3.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;

    @PostMapping
    public UserDTO create(@RequestBody UserCreateDTO request) {
        User user = User.builder().fullName(request.getFullName()).email(request.getEmail()).balance(request.getBalance()).build();
        userRepository.save(user);
        return DTOMapper.toUserDTO(user);
    }

    @GetMapping
    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(DTOMapper::toUserDTO)
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public UserDTO getById(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User tapılmadı"));
        return DTOMapper.toUserDTO(user);
    }
}

