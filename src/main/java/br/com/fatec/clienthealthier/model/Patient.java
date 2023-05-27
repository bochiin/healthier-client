package br.com.fatec.clienthealthier.model;

import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.model.health.SleepPeriod;
import br.com.fatec.clienthealthier.model.health.Weight;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "patients")
@NoArgsConstructor
@PrimaryKeyJoinColumn(name = "ptn_usr_id")
public class Patient extends User {

    @Column(name = "ptn_dt_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "ptn_height", columnDefinition="Decimal(1,2)")
    private double height;

    @Column(name = "ptn_gender", nullable = false, length = 4)
    @Enumerated(EnumType.STRING)
    private Gender gender = Gender.NINF;

    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private List<ECG> ecgData;

    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private List<SleepPeriod> sleepPeriods;

    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private List<Weight> weights;

}
