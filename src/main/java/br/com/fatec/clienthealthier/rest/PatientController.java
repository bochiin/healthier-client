package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.service.PatientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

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


    @GetMapping("/api/patients")
    List<Patient> getAllPatients() {
        return patientService.findAll();
    }

}
