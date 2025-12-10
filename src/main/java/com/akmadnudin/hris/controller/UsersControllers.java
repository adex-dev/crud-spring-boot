package com.akmadnudin.hris.controller;

import com.akmadnudin.hris.model.Users;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/users")
public class UsersControllers {

    private final List<Users> usersList = new ArrayList<>();
    private Long counter = 1L;

    @GetMapping
    public List<Users> getAllUsers() {
        return usersList;
    }

    @GetMapping("/{id}")
    public Object getUserById(@PathVariable Long id) {
        return usersList.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Users createUser(@RequestBody Users request) {
        request.setId(counter);
        usersList.add(request);
        counter++;
        return request;
    }
}
