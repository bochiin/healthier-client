package br.com.fatec.clienthealthier.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Embeddable
@Entity(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Patient.class, name = "patient"),
        @JsonSubTypes.Type(value = Doctor.class, name = "doctor")
})
public abstract class User {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "users_generator"
    )
    @SequenceGenerator(name = "users_generator", sequenceName = "users_seq", allocationSize = 1)
    @EqualsAndHashCode.Exclude
    @Column(name = "usr_id")
    private Long id;

    @Column(name = "usr_name", length = 15, nullable = false)
    private String name;

    @Column(name = "usr_surname", length = 50, nullable = false)
    private String surname;

    @Column(name = "usr_email", nullable = false)
    private String email;

    @Column(name = "usr_ativo", nullable = false)
    private boolean isAtivo= true;

    @Column(name = "usr_password", nullable = false)
    private String password;

    @Column(name = "usr_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserType userType = getUserType();

    @Transient
    @EqualsAndHashCode.Exclude
    private String confirmPassword;

    public User(String name, String surname, String email, String password) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.password = password;
    }

    public abstract UserType getUserType();
}
