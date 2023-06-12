package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.model.health.SleepPeriod;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SleepPeriodRepository extends CrudRepository<SleepPeriod, Long> {

    List<SleepPeriod> findAllByPatientAndDateBetween(Patient patient, LocalDateTime start, LocalDateTime end);

    List<SleepPeriod> findByPatientId(Long id);
}
