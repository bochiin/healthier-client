package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.AssociationDoctorPatient;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AssociationDoctorPatientRepository extends CrudRepository<AssociationDoctorPatient, Long> {

    @Query("SELECT a FROM AssociationDoctorPatient a WHERE a.doctor.id = :id")
    List<AssociationDoctorPatient> findByDoctorId(@Param("id") Long id);

    @Query("SELECT a FROM AssociationDoctorPatient a WHERE a.patient.id = :id")
    AssociationDoctorPatient findByPatientId(@Param("id") Long id);

}
