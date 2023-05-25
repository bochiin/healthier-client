package br.com.fatec.clienthealthier.model.health;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "weight")
@NoArgsConstructor
public class Weight extends DataHealth{

    private double kilogram;

}
