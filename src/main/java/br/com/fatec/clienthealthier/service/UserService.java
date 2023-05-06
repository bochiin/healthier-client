package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.advices.exceptions.UserAlreadyExistsException;
import br.com.fatec.clienthealthier.model.CustomUserDetails;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User newUser(User newUser) {
        User user = userRepository.findByEmail(newUser.getEmail());

        if(user != null)
            throw new UserAlreadyExistsException();

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        return userRepository.save(newUser);
    }


    public User findUserByEmailAndPassword(String email, String password) {
        return userRepository.findByEmailAndPassword(email, passwordEncoder.encode(password));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);

        if(user == null)
            throw new UsernameNotFoundException("User not found.");

        return new CustomUserDetails(user);
    }
}
