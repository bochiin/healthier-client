package br.com.fatec.clienthealthier.config;

import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClientHealthierInitializar {

    private static final Logger LOGGER = LoggerFactory.getLogger(ClientHealthierInitializar.class);

    @Bean
    CommandLineRunner initDatabase(UserRepository repository) {
        return args -> {
            LOGGER.info("Preloding " + repository.save(new User("André", "Daniel", "andre.gomes@gmail.com", "andre123")));
            LOGGER.info("Preloding " + repository.save(new User("Tallita", "Lopes", "tallita.lopes@gmail.com", "tallita123")));
        };
    }

}
