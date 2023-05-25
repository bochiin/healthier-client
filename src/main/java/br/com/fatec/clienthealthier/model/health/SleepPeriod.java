package br.com.fatec.clienthealthier.model.health;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "sleepPeriod")
@NoArgsConstructor
public class SleepPeriod extends DataHealth {

    private LocalDateTime dateStart;
    private LocalDateTime dateEnd;

}
