package br.com.fatec.clienthealthier.service;

import br.com.fatec.clienthealthier.model.Chat;
import br.com.fatec.clienthealthier.model.Message;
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

    public Chat createChat(Chat chat) {
        return chatRepository.save(chat);
    }

    public Message createMessage(Message message) {
        return messageRepository.save(message);
    }
}
