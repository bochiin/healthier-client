package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.Patient;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.SequenceGenerator;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "ecg")
@NoArgsConstructor
@PrimaryKeyJoinColumn(name = "ecg_dth_id")
public class ECG extends DataHealth {

    @Column(name="ecg_rate", precision=10, scale=8, nullable = false)
    private BigDecimal rate;

    @Column(name="ecg_time", nullable = false)
    private LocalTime time;

    public ECG(BigDecimal rate, LocalTime time, Patient patient) {
        this.rate = rate;
        this.time = time;

        setPatient(patient);
    }
}
