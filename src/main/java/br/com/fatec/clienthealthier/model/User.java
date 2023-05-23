package br.com.fatec.clienthealthier.model;

import br.com.fatec.clienthealthier.model.health.ECG;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity(name = "users")
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "users_generator"
    )
    @SequenceGenerator(name = "users_generator", sequenceName = "users_seq", allocationSize = 1)
    @EqualsAndHashCode.Exclude
    private Long id;

    private String name;
    private String surname;
    private String email;
    private String password;

    @Transient
    @EqualsAndHashCode.Exclude
    private String confirmPassword;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<ECG> ecgData;

    public User(String name, String surname, String email, String password) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.password = password;
    }

}
