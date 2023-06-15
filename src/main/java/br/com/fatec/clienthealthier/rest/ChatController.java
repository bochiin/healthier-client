package br.com.fatec.clienthealthier.rest;


import br.com.fatec.clienthealthier.model.Chat;
import br.com.fatec.clienthealthier.model.Message;
import br.com.fatec.clienthealthier.service.ChatService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    private final ChatService chatService;

    private SimpMessagingTemplate simpMessagingTemplate;

    public ChatController(ChatService chatService, SimpMessagingTemplate simpMessagingTemplate) {
        this.chatService = chatService;
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @GetMapping("/api/chat")
    public Chat findChatByDoctorAndPacientId(@RequestParam String doctor_id, @RequestParam String pacient_id) {
        return chatService.findChatByDoctorAndPacient(Long.parseLong(doctor_id), Long.parseLong(pacient_id));
    }

    @GetMapping("/api/chatFindCreate/{doctorId}/{patientId}")
    public Chat findCreateChatByDoctorAndPacientId(@PathVariable String doctorId, @PathVariable String patientId) {
        return chatService.findCreateChatByDoctorAndPacient(Long.parseLong(doctorId), Long.parseLong(patientId));
    }


    @PostMapping("/api/chat")
    public Chat createChat(@RequestBody Chat chat) {
        return chatService.createChat(chat);
    }

    @MessageMapping("/sendMessage/{to}")
    public void createMessage(@DestinationVariable String to, @Payload Message messageJson) {

        chatService.createMessage(messageJson);

        simpMessagingTemplate.convertAndSend("/chat/messages/" + to, messageJson);
    }


}
