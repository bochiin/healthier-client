package br.com.fatec.clienthealthier.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "association_doctor_patient")
public class AssociationDoctorPatient {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "association_doctor_pacient_generator"
    )
    @SequenceGenerator(name = "association_doctor_pacient_generator", sequenceName = "association_doctor_patient_seq", allocationSize = 1)
    private Long id;

    @OneToOne
    @JoinColumn(name = "ass_doctor_id")
    private Doctor doctor;

    @OneToOne
    @JoinColumn(name = "ass_patient_id")
    private Patient patient;

}
