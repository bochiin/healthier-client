package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/api/users")
    Set<User> findAllUsers() {
        return service.findAllUsers();
    }
}
