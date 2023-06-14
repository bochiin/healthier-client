package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PatientController {

    private PatientService patientService;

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
    void updatePasswordPatient(@RequestBody Patient patient, @PathVariable String oldPassword, @PathVariable String newPassword) {
        patientService.updatePassword(patient, oldPassword, newPassword);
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
