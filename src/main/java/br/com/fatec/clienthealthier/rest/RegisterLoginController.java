package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.advices.exceptions.UserValidationException;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RegisterLoginController {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterLoginController.class);
    private final UserService service;

    public RegisterLoginController(UserService service) {
        this.service = service;
    }

    @PostMapping("/registerPatient")
    ResponseEntity<Object> newPatient(@RequestBody Patient newPatient) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.newUserPatient(newPatient));

        } catch (UserValidationException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

        } catch (Exception e){
            LOGGER.error(e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro inesperado");
        }
    }

}
