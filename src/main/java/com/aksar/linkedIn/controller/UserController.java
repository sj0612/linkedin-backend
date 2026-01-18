package com.aksar.linkedIn.controller;

import com.aksar.linkedIn.model.User;
import com.aksar.linkedIn.repository.SearchRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
public class UserController {

    @Autowired
    MongoRepository repo;

    @Autowired
    SearchRepository srepo;

    @RequestMapping(value="/")
    public void redirect(HttpServletResponse response) throws IOException {
        response.sendRedirect("/swagger-ui.html");
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/user/{keyword}")
    public ResponseEntity<List<User>> getSpecificUsers(@PathVariable String keyword){
        return ResponseEntity.ok(srepo.findByText(keyword));
    }

    @PostMapping("/user")
    public ResponseEntity<User> addUser(@RequestBody User user){
        repo.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
