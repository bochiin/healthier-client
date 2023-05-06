package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.health.ECG;
import org.springframework.data.repository.CrudRepository;

public interface ECGRepository extends CrudRepository<ECG, Long> {
}
