package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {

    User findByEmailAndPassword(String email, String password);

    User findByEmail(String email);
}
