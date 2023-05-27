package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.advices.exceptions.UserAlreadyExistsException;
import br.com.fatec.clienthealthier.advices.exceptions.UserNotFoundException;
import br.com.fatec.clienthealthier.advices.exceptions.UserValidationException;
import br.com.fatec.clienthealthier.model.CustomUserDetails;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.util.Streamable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User newUser(User newUser) {
        User user = userRepository.findByEmail(newUser.getEmail());

        if(user != null)
            throw new UserAlreadyExistsException();

            if(validatePassword(newUser.getPassword()))
            throw new UserValidationException("Senha incorreta.");

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        return userRepository.save(newUser);
    }


    public User findUserByEmailAndPassword(String email, String password) {
        return userRepository.findByEmailAndPassword(email, passwordEncoder.encode(password));
    }

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);

        if(user == null)
            throw new UsernameNotFoundException("User not found.");

        return new CustomUserDetails(user);
    }

    public boolean validatePassword(String password) {
        String specialCharacteres = "!@#$%&*()'+,-./:;<=>?[]^_`{|}";

        boolean lenght = false;
        boolean upperCase = false;
        boolean lowerCase = false;
        boolean specialCharactere = false;

        char[] letters = password.toCharArray();

        if(password.trim().length() > 7)
            lenght = true;

        for (char c : letters) {
            if (Character.isUpperCase(c))
                upperCase = true;

            if (Character.isLowerCase(c))
                lowerCase = true;

            if (specialCharacteres.contains(Character.toString(c)))
                specialCharactere = true;
        }

        return upperCase && lowerCase && specialCharactere && lenght;
    }

    public Set<User> findAllUsers() {
        return Streamable.of(userRepository.findAll()).toSet();
    }

    public User findUserById(Long id) {
        Optional<User> optional = userRepository.findById(id);

        if(optional.isEmpty())
            throw new UserNotFoundException();

        return optional.get();
    }
}
