package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.User;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@MappedSuperclass
public abstract class DataHealth {

    @Id
    @GeneratedValue
    @EqualsAndHashCode.Exclude
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="user_id", referencedColumnName= "id", nullable = false)
    private User user;

    @Column(name = "date", nullable = false)
    public LocalDateTime date;

}
