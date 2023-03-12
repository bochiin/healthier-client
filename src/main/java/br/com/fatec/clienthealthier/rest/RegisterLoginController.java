package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.advices.UserNotFoundException;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegisterLoginController {

    private final UserService service;

    public RegisterLoginController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    User newUser(@RequestBody User newUser) {
        return service.newUser(newUser);
    }

    @PostMapping("/login")
    User login(@RequestBody User user) {
        User consultUser = service.findUserByEmailAndPassword(user.getEmail(), user.getPassword());

        if(consultUser == null)
            throw new UserNotFoundException();

        return user;
    }


}
