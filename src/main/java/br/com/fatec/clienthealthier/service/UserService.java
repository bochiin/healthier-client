package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.advices.exceptions.UserAlreadyExistsException;
import br.com.fatec.clienthealthier.advices.exceptions.UserNotFoundException;
import br.com.fatec.clienthealthier.advices.exceptions.UserValidationException;
import br.com.fatec.clienthealthier.model.*;
import br.com.fatec.clienthealthier.repository.AdministratorRepository;
import br.com.fatec.clienthealthier.repository.DoctorRepository;
import br.com.fatec.clienthealthier.repository.PatientRepository;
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
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AdministratorRepository administratorRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, DoctorRepository doctorRepository, PatientRepository patientRepository,
                       AdministratorRepository administratorRepository, PasswordEncoder passwordEncoder) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.administratorRepository = administratorRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private void validateNewUser(User newUser) {
        User user = userRepository.findByEmail(newUser.getEmail());

        if(user != null)
            throw new UserAlreadyExistsException();

        validatePassword(newUser.getPassword());

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
    }

    @Transactional
    public Patient newUserPatient(Patient newUserPatient) {
        validateNewUser(newUserPatient);

        return patientRepository.save(newUserPatient);
    }

    @Transactional
    public Doctor newUserDoctor(Doctor newUserDoctor) {
        validateNewUser(newUserDoctor);

        return doctorRepository.save(newUserDoctor);
    }

    @Transactional
    public Administrator newUserAdministrator(Administrator newAdministrator) {
        validateNewUser(newAdministrator);

        return administratorRepository.save(newAdministrator);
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

    public void validatePassword(String password) {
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

        if (!upperCase)
            throw new UserValidationException("Senha não possui caracter maiúsculo");

        if (!lowerCase)
            throw new UserValidationException("Senha não possui caracter minúsculo");

        if (!specialCharactere)
            throw new UserValidationException("Senha não possui caracter especial");

        if (!lenght)
            throw new UserValidationException("Senha possui menos de 8 caracteres");
    }

    public Patient findPatientByEmail(String email){
        return patientRepository.findByEmail(email);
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
