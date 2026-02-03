package com.example.demo.controller;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import com.example.demo.service.DemoService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final DemoService demoService;


    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers(HttpServletRequest request, HttpServletResponse response) {
        System.out.println(request.getMethod());
        List<User> users = demoService.getAllUsers();
        return (ResponseEntity<List<UserDTO>>) response;
    }

    @GetMapping("/greet")
    public String greeting() {
        return "Hello world";
    }

    @PostMapping("/users")
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO user) {
        UserDTO createdUser = demoService.createUser(user);
        return ResponseEntity.ok(createdUser);
    }

}
@PostMapping("/test/login")
public ResponseEntity<String> login(HttpServletResponse response) {
    String token = JwtTokenUtil.generateToken(1,"user@gmail.com");
    Cookie cookie = new Cookie("jwt", token);

}
