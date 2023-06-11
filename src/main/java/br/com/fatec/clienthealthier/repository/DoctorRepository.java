package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Doctor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface DoctorRepository extends CrudRepository<Doctor, Long> {

    @Transactional
    @Modifying
    @Query("UPDATE #{#entityName} d SET d.isAtivo = :ativo WHERE d.id = :id")
    void changeDoctorState(@Param("ativo") Boolean isActive, @Param("id") Long id);
}
