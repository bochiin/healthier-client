package br.com.fatec.clienthealthier.model;

import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity(name = "administrators")
@JsonTypeName("administrator")
@PrimaryKeyJoinColumn(name = "adm_usr_id")
public class Administrator extends User {

}
