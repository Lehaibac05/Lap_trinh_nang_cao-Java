package com.example.demo.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entities.User;
import com.example.demo.HelloWorld;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.Services.UserService;
import com.example.demo.Utils.Errors.IdInvalidException;

@RestController
public class UserController {

    // @Autowired
    // private UserRepository userRepository;
    // @Autowired
    // private HelloWorld helloWorld;
    private final UserRepository userRepository;
    private final HelloWorld helloWorld;
    private final UserService userService;

    public UserController(UserRepository userRepository, HelloWorld helloWorld, UserService userService) {
        this.userRepository = userRepository;
        this.helloWorld = helloWorld;
        this.userService = userService;
    }

    // Create a new user
    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User newUser = this.userService.handleCreate(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    // Get user by ID
    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = this.userService.fetchUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    // Get all users
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUser() {
        return ResponseEntity.status(HttpStatus.OK).body(this.userService.fetchAllUser());
    }

    // Update an existing user
    @PatchMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updateUser = this.userService.fetchUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(updateUser);
    }

    // Delete a user
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) throws IdInvalidException {
        if (id >= 100) {
            throw new IdInvalidException("Id should be less than 100");
        }
        this.userService.handleDelete(id);
        return ResponseEntity.ok("deleted successfully");
    }

}
