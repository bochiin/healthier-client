package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.Patient;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Embeddable
@Entity(name = "data_health")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
public abstract class DataHealth {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "data_health_generator"
    )
    @SequenceGenerator(name = "data_health_generator", sequenceName = "data_health_seq", allocationSize = 1)
    @EqualsAndHashCode.Exclude
    @Column(name = "dth_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="dth_ptn_usr_id", referencedColumnName= "ptn_usr_id", nullable = false)
    @JsonAlias({"patientVO", "patient"})
    private Patient patient;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @Column(name = "dth_date", nullable = false)
    public LocalDateTime date;

}
