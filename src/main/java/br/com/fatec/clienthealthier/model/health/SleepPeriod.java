package br.com.fatec.clienthealthier.model.health;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "sleep_periods")
@NoArgsConstructor
@PrimaryKeyJoinColumn(name = "slp_dth_id")
public class SleepPeriod extends DataHealth {

    @Column(name = "slp_date_start", nullable = false)
    private LocalDateTime dateStart;

    @Column(name = "slp_date_end", nullable = false)
    private LocalDateTime dateEnd;

}
