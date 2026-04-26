package tech.viniciusdias.ecommerce.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.viniciusdias.ecommerce.controller.dto.CreateUserDto;
import tech.viniciusdias.ecommerce.entity.UserEntity;
import tech.viniciusdias.ecommerce.service.UserService;

import java.net.URI;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Void> createUser(@RequestBody  CreateUserDto dto) {
        UserEntity user = userService.createUser(dto);
        return ResponseEntity.created(URI.create("/users/" + user.getUuid())).build();
    }
}
