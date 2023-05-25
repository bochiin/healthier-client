package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.Patient;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "ecg")
@NoArgsConstructor
public class ECG extends DataHealth {

    private double rate;
    private LocalTime time;

    public ECG(double rate, LocalTime time, Patient patient) {
        this.rate = rate;
        this.time = time;

        setPatient(patient);
    }
}
