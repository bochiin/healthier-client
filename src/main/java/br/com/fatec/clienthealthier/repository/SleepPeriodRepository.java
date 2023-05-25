package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.health.SleepPeriod;
import org.springframework.data.repository.CrudRepository;

public interface SleepPeriodRepository extends CrudRepository<SleepPeriod, Long> {
}
