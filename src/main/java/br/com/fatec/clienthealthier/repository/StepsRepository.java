package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.health.Steps;
import org.springframework.data.repository.CrudRepository;

public interface StepsRepository extends CrudRepository<Steps, Long> {
}
