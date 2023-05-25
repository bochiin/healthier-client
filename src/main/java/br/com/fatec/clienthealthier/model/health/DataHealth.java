package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.Patient;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@MappedSuperclass
public abstract class DataHealth {

    @Id
    @GeneratedValue
    @EqualsAndHashCode.Exclude
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="dth_ptn_usr_id", referencedColumnName= "ptn_usr_id", nullable = false)
    private Patient patient;

    @Column(name = "date", nullable = false)
    public LocalDateTime date;

}
