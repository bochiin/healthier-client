package br.com.fatec.clienthealthier.repository;

import br.com.fatec.clienthealthier.model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.util.Streamable;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

@ActiveProfiles("test")
@DataJpaTest(properties = { "spring.jpa.hibernate.ddl-auto=create" })
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;


    @BeforeEach
    public void setup() {
        userRepository.deleteAll();
    }


    @Test
    public void testSaveUser() {
        User user = new User();
        user.setName("teste");
        user.setSurname("teste");

        userRepository.save(user);

        Iterable<User> all = userRepository.findAll();

        List<User> users = Streamable.of(all).toList();

        Assertions.assertEquals(1, users.size());
        Assertions.assertEquals(user, users.get(0));
    }
}