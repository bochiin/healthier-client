package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Doctor;
import org.springframework.data.repository.CrudRepository;

public interface DoctorRepository extends CrudRepository<Doctor, Long> {
}
