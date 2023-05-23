package br.com.fatec.clienthealthier.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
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

    @OneToOne
    @JoinColumn(name = "user_sent_id")
    private User userSent;

    @ManyToOne
    @JsonBackReference
    private Chat chat;
}
