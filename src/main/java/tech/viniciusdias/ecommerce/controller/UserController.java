package tech.viniciusdias.ecommerce.controller;


import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.viniciusdias.ecommerce.controller.dto.ApiResponse;
import tech.viniciusdias.ecommerce.controller.dto.CreateUserDto;
import tech.viniciusdias.ecommerce.controller.dto.PaginationDto;
import tech.viniciusdias.ecommerce.entity.UserEntity;
import tech.viniciusdias.ecommerce.service.UserService;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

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

    @GetMapping
    public ResponseEntity<ApiResponse<UserEntity>> listUsers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int pageSize) {
        Page<UserEntity> users = userService.findAll(page, pageSize);
        PaginationDto paginationDto = new PaginationDto(users.getNumber(), users.getSize(), users.getTotalElements(), users.getTotalPages());
        ApiResponse<UserEntity> apiResponse = new ApiResponse<>(users.getContent(),paginationDto);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserEntity> findUserById(@PathVariable UUID userId) {
        Optional<UserEntity> user = userService.findById(userId);
        return user.isPresent() ? ResponseEntity.ok(user.get()) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUserById(@PathVariable UUID userId) {
        boolean userExists = userService.deleteById(userId);
        return userExists ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
