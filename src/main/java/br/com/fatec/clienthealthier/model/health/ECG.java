package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.Patient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "ecg")
@NoArgsConstructor
public class ECG extends DataHealth {

    @Column(name="ecg_rate", precision=2, scale=8)
    private BigDecimal rate;

    @Column(name="ecg_time")
    private LocalTime time;

    public ECG(BigDecimal rate, LocalTime time, Patient patient) {
        this.rate = rate;
        this.time = time;

        setPatient(patient);
    }
}
