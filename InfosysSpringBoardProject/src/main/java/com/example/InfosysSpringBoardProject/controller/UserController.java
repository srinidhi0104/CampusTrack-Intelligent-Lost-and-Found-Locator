//package com.example.InfosysSpringBoardProject.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import com.example.InfosysSpringBoardProject.model.User;
//import com.example.InfosysSpringBoardProject.repository.UserRepository;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin(origins = "*")
//public class UserController {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//
//    @PostMapping("/register")
//    public ResponseEntity<String> registerUser(@RequestBody User user){
//        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
//        if(existingUser.isPresent()){
//            return ResponseEntity.badRequest().body("Email already exists");
//        }
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        userRepository.save(user);
//        return ResponseEntity.ok("Successfully Registered");
//    }
//
//    @GetMapping("/login")
//    public ResponseEntity<String> loginUser(@RequestBody User user){
//        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
//        if(existingUser.isPresent()){
//            User u = existingUser.get();
//            if(passwordEncoder.matches(user.getPassword(), u.getPassword())){
//                return ResponseEntity.ok("Login Successful");
//            } else {
//                return ResponseEntity.status(401).body("Invalid Credentials");
//            }
//        } else {
//            return ResponseEntity.status(401).body("User not found");
//        }
//    }
//}



package com.example.InfosysSpringBoardProject.controller;

import com.example.InfosysSpringBoardProject.model.User;
import com.example.InfosysSpringBoardProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")  // Allows requests from your HTML pages
@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // -------- Register Endpoint --------
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists!");
        }
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully!");
    }

    // -------- Login Endpoint --------
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user) {
        return userRepository.findByEmail(user.getEmail())
                .map(existingUser -> {
                    if (existingUser.getPassword().equals(user.getPassword())) {
                        return ResponseEntity.ok("Login successful!");
                    } else {
                        return ResponseEntity.status(401).body("Invalid password!");
                    }
                })
                .orElse(ResponseEntity.status(401).body("Invalid email!"));
    }

    // -------- Optional root endpoint --------
    @GetMapping("/")
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("Welcome! Use /api/register or /api/login");
    }
}
