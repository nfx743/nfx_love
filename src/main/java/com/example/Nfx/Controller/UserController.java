package com.example.Nfx.Controller;

import com.example.Nfx.Repository.UserRepository;
import com.example.Nfx.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/login")
    public User login(@RequestParam String pin) {

        return repo.findByPin(pin).orElseGet(() -> {
            User u = new User();
            u.setPin(pin);
            u.setLoveId("LOVE-" + new Random().nextInt(999999));
            return repo.save(u);
        });
    }

    @GetMapping("/find/{loveId}")
    public User findMatch(@PathVariable String loveId) {
        return repo.findByLoveId(loveId)
                .orElseThrow(() -> new RuntimeException("No Match Found"));
    }
}