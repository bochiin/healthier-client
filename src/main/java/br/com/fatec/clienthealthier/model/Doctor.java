package br.com.fatec.clienthealthier.model;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Data;

@Data
@Entity(name = "doctors")
@JsonTypeName("doctor")
@PrimaryKeyJoinColumn(name = "dtr_usr_id")
public class Doctor extends User {

    @Column(name = "dtr_crm", length = 15, nullable = false)
    private String crm;

}
