package br.com.fatec.clienthealthier.model;

import br.com.fatec.clienthealthier.model.health.ECG;
import br.com.fatec.clienthealthier.model.health.SleepPeriod;
import br.com.fatec.clienthealthier.model.health.Weight;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;

import java.util.List;

@Entity(name = "patients")
@PrimaryKeyJoinColumn(name = "ptn_usr_id")
public class Patient extends User {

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
