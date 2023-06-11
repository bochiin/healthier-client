package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Patient;
import org.springframework.data.repository.CrudRepository;

public interface PatientRepository extends CrudRepository<Patient, Long> {

    Patient findByEmail(String email);

}
