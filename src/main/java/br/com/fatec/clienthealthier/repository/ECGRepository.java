package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.model.health.ECG;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ECGRepository extends CrudRepository<ECG, Long> {

    List<ECG> findAllByPatientAndDateAfter(Patient patient, LocalDateTime localDateTime);

}
