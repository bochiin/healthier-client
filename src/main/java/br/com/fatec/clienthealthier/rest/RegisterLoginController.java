package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegisterLoginController {

    private final UserService service;

    public RegisterLoginController(UserService service) {
        this.service = service;
    }

    @PostMapping("/registerPatient")
    Patient newPatient(@RequestBody Patient newPatient) {
        return service.newUserPatient(newPatient);
    }

    @PostMapping("/registerDoctor")
    Doctor newDoctor(@RequestBody Doctor newDoctor) {
        return service.newUserDoctor(newDoctor);
    }


}
