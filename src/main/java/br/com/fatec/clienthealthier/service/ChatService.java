package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.model.Chat;
import br.com.fatec.clienthealthier.model.Doctor;
import br.com.fatec.clienthealthier.model.Message;
import br.com.fatec.clienthealthier.model.Patient;
import br.com.fatec.clienthealthier.repository.ChatRepository;
import br.com.fatec.clienthealthier.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChatService {


    private final ChatRepository chatRepository;
    private final MessageRepository messageRepository;

    @Autowired
    public ChatService(ChatRepository chatRepository, MessageRepository messageRepository) {
        this.chatRepository = chatRepository;
        this.messageRepository = messageRepository;
    }

    public Chat findChatByDoctorAndPacient(Long doctor_id, Long pacient_id) {
        return chatRepository.findChatByDoctorAndPacient(doctor_id, pacient_id);
    }

    public Chat findCreateChatByDoctorAndPacient(Long doctor_id, Long pacient_id) {
        Chat chatDataBase = chatRepository.findChatByDoctorAndPacient(doctor_id, pacient_id);

        if (chatDataBase != null)
            return chatDataBase;

        Doctor doctor = new Doctor();
        doctor.setId(doctor_id);

        Patient patient = new Patient();
        patient.setId(pacient_id);

        Chat newChat = new Chat();
        newChat.setDoctor(doctor);
        newChat.setPacient(patient);

        return createChat(newChat);
    }

    public Chat createChat(Chat chat) {
        return chatRepository.save(chat);
    }

    public Message createMessage(Message message) {
        return messageRepository.save(message);
    }
}
