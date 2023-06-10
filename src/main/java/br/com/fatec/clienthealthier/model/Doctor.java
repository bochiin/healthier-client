package br.com.fatec.clienthealthier.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Data;

@Data
@Entity(name = "doctors")
@PrimaryKeyJoinColumn(name = "dtr_usr_id")
public class Doctor extends User {

    @Column(name = "dtr_crm", length = 15, nullable = false)
    private String crm;

    @Override
    public UserType getUserType() {
        return UserType.DOCTOR;
    }
}
