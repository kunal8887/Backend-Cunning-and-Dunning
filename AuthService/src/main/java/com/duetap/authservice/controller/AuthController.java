package com.duetap.authservice.controller;


import com.duetap.authservice.dto.LoginDTO;
import com.duetap.authservice.dto.RegisterDTO;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//put-updating
//get-receiving data from server
//post-creating data on server
//delete-deleting data from server
//patch-updating specific data on server

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @PostMapping("/login")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterDTO registerDTO){
        return new ResponseEntity<>(HttpEntity.EMPTY, HttpStatus.CREATED)  ;
    }
    //Login
    @PostMapping("/register")
    public ResponseEntity<?> login(@RequestBody @Valid LoginDTO loginDTO){
        return new ResponseEntity<>(HttpEntity.EMPTY, HttpStatus.CREATED);
    }

    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to Duetap Auth Service";
    }
    //Logout
    //Forgot Password
    //Reset Password



}



