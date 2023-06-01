package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.health.Weight;
import org.springframework.data.repository.CrudRepository;

public interface WeightRepository extends CrudRepository<Weight, Long> {
}
