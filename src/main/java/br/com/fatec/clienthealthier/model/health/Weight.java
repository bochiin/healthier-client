package br.com.fatec.clienthealthier.model.health;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "weights")
@NoArgsConstructor
@PrimaryKeyJoinColumn(name = "wgt_dth_id")
public class Weight extends DataHealth {

    @Column(name = "wgt_kilograms", columnDefinition="Decimal(5,2)", nullable = false)
    private double kilograms;

}
