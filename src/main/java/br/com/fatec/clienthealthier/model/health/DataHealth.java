package br.com.fatec.clienthealthier.model.health;

import br.com.fatec.clienthealthier.model.User;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@MappedSuperclass
public abstract class DataHealth {

    @Id
    @GeneratedValue
    @EqualsAndHashCode.Exclude
    private Long id;

    @ManyToOne
    @JoinColumn(name="user_id", referencedColumnName= "id")
    private User user;

    @Column(name = "date", nullable = false)
    public LocalDateTime date;

}
