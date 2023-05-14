package br.com.fatec.clienthealthier.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Message {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "message_generator"
    )
    @SequenceGenerator(name = "message_generator", sequenceName = "message_seq", allocationSize = 1)
    private Long id;

    private String message;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_sent_id")
    private User user_sent;
}
