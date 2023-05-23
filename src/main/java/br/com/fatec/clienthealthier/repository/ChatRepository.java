package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ChatRepository extends JpaRepository<Chat, Integer> {

    @Query("SELECT c FROM Chat c where doctor.id = :doctor_id and pacient.id = :pacient_id")
    Chat findChatByDoctorAndPacient(@Param("doctor_id") Long doctorId, @Param("pacient_id") Long pacientId);

}
