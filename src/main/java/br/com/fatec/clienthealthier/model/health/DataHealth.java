package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.Patient;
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
    private Patient patient;

    @Column(name = "dth_date", nullable = false)
    public LocalDateTime date;

}
