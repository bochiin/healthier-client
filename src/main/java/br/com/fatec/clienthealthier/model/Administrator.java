package br.com.fatec.clienthealthier.model;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity(name = "administrators")
@PrimaryKeyJoinColumn(name = "adm_usr_id")
public class Administrator extends User {

    @Override
    public UserType getUserType() {
        return UserType.ADMINISTRATOR;
    }
}
