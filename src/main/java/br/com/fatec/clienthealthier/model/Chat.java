package br.com.fatec.clienthealthier.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@Table(name = "chats")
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

    @OneToOne
    @JoinColumn(name = "cht_doctor_id")
    private Doctor doctor;

    @OneToOne
    @JoinColumn(name = "cht_patient_id")
    private Patient pacient;

    @OneToMany(mappedBy = "chat", orphanRemoval = true)
    @JsonManagedReference
    private List<Message> messages;

}
