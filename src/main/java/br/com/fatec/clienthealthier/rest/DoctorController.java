package br.com.fatec.clienthealthier.rest;


import br.com.fatec.clienthealthier.advices.exceptions.UserNotFoundException;
import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.repository.DoctorRepository;
import br.com.fatec.clienthealthier.service.UserService;
import org.springframework.data.util.Streamable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class DoctorController {

    private final DoctorRepository repository;

    private final UserService userService;

    public DoctorController(DoctorRepository repository, UserService userService) {
        this.repository = repository;
        this.userService = userService;
    }

    @GetMapping("/api/doctors")
    public List<Doctor> findAllDoctors() {
        return Streamable.of(repository.findAll()).toList();
    }

    @GetMapping(value = "/api/doctor/{id}")
    User findUserById(@PathVariable(name = "id") String id) {
        Optional<Doctor> optional = repository.findById(Long.valueOf(id));

        if(optional.isEmpty())
            throw new UserNotFoundException();

        return optional.get();
    }

    @PostMapping("/registerDoctor")
    Doctor newDoctor(@RequestBody Doctor newDoctor) {
        return userService.newUserDoctor(newDoctor);
    }

    @PutMapping("/api/editDoctor")
    void editDoctor(@RequestBody Doctor editDoctor) {
        Doctor doctor = repository.findById(editDoctor.getId()).get();

        editDoctor.setPassword(doctor.getPassword());

        repository.save(editDoctor);
    }

    @DeleteMapping("/api/inactivateDoctor")
    void inactivateDoctor(@RequestBody Doctor doctor) {
        repository.changeDoctorState(doctor.isAtivo(), doctor.getId());
    }
 }
