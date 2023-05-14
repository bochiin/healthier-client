package br.com.fatec.clienthealthier.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Chat {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "chat_generator"
    )
    @SequenceGenerator(name = "chat_generator", sequenceName = "chat_seq", allocationSize = 1)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    private User doctor_id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pacient_id")
    private User pacient_id;

}
