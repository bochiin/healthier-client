package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.advices.exceptions.UserNotFoundException;
import br.com.fatec.clienthealthier.advices.exceptions.UserValidationException;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private List<Patient> findAllPacients() {
        return Streamable.of(repository.findAll()).toList();
    }

    public Patient findById(Long idPatient){
        Optional<Patient> optional = repository.findById(idPatient);

        if (optional.isEmpty())
            throw new UserNotFoundException();

        return optional.get();
    }

    public Patient updatePassword(Patient patient, String oldPassword, String newPassword){
        Patient patientBase = findById(patient.getId());

        if (!passwordEncoder.matches(oldPassword, patientBase.getPassword()))
            throw new UserValidationException("Senha antiga inválida");

        userService.validatePassword(newPassword);
        patientBase.setPassword(passwordEncoder.encode(newPassword));
        return save(patientBase);
    }

    public Patient save(Patient patient){
        return repository.save(patient);
    }

    public List<Patient> findAll() {
        return Streamable.of(repository.findAll()).toList();
    }
}
