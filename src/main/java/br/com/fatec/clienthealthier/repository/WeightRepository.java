package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.model.health.Weight;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface WeightRepository extends CrudRepository<Weight, Long> {

    List<Weight> findAllByPatientAndDateBetween(Patient patient, LocalDateTime start, LocalDateTime end);

    List<Weight> findAllByPatient(Patient patient);
}
