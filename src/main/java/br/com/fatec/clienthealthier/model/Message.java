package br.com.fatec.clienthealthier.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "messages")
public class Message {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "message_generator"
    )
    @SequenceGenerator(name = "message_generator", sequenceName = "message_seq", allocationSize = 1)
    private Long id;

    @Column(name = "msg_content")
    private String content;

    @Column(name = "msg_time_sent")
    private LocalDateTime timeSent;

    @OneToOne
    @JoinColumn(name = "msg_usr_sent_id")
    private User userSent;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "msg_cht_id")
    private Chat chat;
}
