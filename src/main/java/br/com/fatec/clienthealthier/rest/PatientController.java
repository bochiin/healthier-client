package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.advices.exceptions.UserValidationException;
import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.service.PatientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PatientController {

    private PatientService patientService;

    private static final Logger LOGGER = LoggerFactory.getLogger(PatientController.class);

    public PatientController(PatientService patientService){
        this.patientService = patientService;
    }

    @PutMapping("/api/updatePatient")
    void updatePatient(@RequestBody Patient editPatient) {
        // Verifica se paciente está registrado
        patientService.findById(editPatient.getId());
        patientService.save(editPatient);
    }

    @PutMapping("/api/updatePasswordPatient/{oldPassword}/{newPassword}")
    ResponseEntity<Object> updatePasswordPatient(@RequestBody Patient patient, @PathVariable String oldPassword, @PathVariable String newPassword) {

        try {
            Patient patientUpdated = patientService.updatePassword(patient, oldPassword, newPassword);
            return ResponseEntity.status(HttpStatus.OK).body(patientUpdated);

        } catch (UserValidationException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

        } catch (Exception e){
            LOGGER.error(e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro inesperado");
        }

    }

    @GetMapping("/api/patients")
    List<Patient> getAllPatients() {
        return patientService.findAll();
    }

    @GetMapping("/api/patient/{id}")
    Patient getPatientById(@PathVariable Long id) {

        return patientService.findById(id);
    }

}
