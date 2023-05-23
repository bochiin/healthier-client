package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
}
