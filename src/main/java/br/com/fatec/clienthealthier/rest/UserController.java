package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.advices.UserNotFoundException;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }


    @PostMapping("/user")
    User newUser(@RequestBody User newUser) {
        return repository.save(newUser);
    }

    @GetMapping("/user/{id}")
    User findUserById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(UserNotFoundException::new);
    }

    @PutMapping("/user/{id}")
    User updateUser(@RequestBody User newUser, @PathVariable Long id) {
        return repository.findById(id)
                .map(user -> {
                    user.setEmail(newUser.getEmail());
                    user.setName(newUser.getName());
                    user.setSurname(newUser.getSurname());
                    user.setPassword(newUser.getPassword());

                    return repository.save(user);
                }).orElse(null);
    }

    @DeleteMapping("/user/{id}")
    void deleteUser(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
