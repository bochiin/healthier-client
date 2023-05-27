package br.com.fatec.clienthealthier.model.health;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "weights")
@NoArgsConstructor
public class Weight extends DataHealth {

    @Column(name = "wgt_kilograms", columnDefinition="Decimal(3,2)")
    private double kilograms;

}
