package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.model.AssociationDoctorPatient;
import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.repository.AssociationDoctorPatientRepository;
import br.com.fatec.clienthealthier.repository.DoctorRepository;
import br.com.fatec.clienthealthier.repository.PatientRepository;
import org.springframework.data.util.Streamable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AssociationDoctorPatientController {

    private final AssociationDoctorPatientRepository repository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AssociationDoctorPatientController(AssociationDoctorPatientRepository repository, DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.repository = repository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @PostMapping("/api/associationDoctorPatient")
    AssociationDoctorPatient createAssociation(@RequestBody AssociationDoctorPatient association) {
        AssociationDoctorPatient save = repository.save(association);

        Doctor doctor = doctorRepository.findById(association.getDoctor().getId()).get();
        Patient patient = patientRepository.findById(association.getPatient().getId()).get();

        save.setDoctor(doctor);
        save.setPatient(patient);

        return save;
    }

    @GetMapping("/api/associationDoctorPatient")
    List<AssociationDoctorPatient> getAllAssociations() {
        return Streamable.of(repository.findAll()).toList();
    }
}
