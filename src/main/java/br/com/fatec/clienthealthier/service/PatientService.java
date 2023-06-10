package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    private List<Patient> findAllPacients() {
        return Streamable.of(repository.findAll()).toList();
    }
}
