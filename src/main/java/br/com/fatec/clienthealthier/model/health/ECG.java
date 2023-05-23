package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.User;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "ecg")
@NoArgsConstructor
public class ECG extends DataHealth {

    private double rate;
    private long time;

    public ECG(double rate, long time, User user) {
        this.rate = rate;
        this.time = time;

        setUser(user);
    }
}
