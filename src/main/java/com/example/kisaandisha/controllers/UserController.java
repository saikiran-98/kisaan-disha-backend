package com.example.kisaandisha.controllers;


import com.example.kisaandisha.enities.Users;
import com.example.kisaandisha.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepo userRepo;

    @GetMapping("/{id}")
    public Users getUser(
            @PathVariable Integer id) {

        return userRepo
                .findById(Long.valueOf(id))
                .orElseThrow();
    }

    @PutMapping("/{id}")
    public Users updateUser(
            @PathVariable Integer id,
            @RequestBody Users request) {

        Users user =
                userRepo.findById(Long.valueOf(id))
                        .orElseThrow(() ->
                                new RuntimeException("User not found"));

        user.setVillage(request.getVillage());
        user.setDistrict(request.getDistrict());
        user.setState(request.getState());

        return userRepo.save(user);
    }
}
