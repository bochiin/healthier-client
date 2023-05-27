package br.com.fatec.clienthealthier.rest;


import br.com.fatec.clienthealthier.model.Chat;
import br.com.fatec.clienthealthier.model.Message;
import br.com.fatec.clienthealthier.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/api/chat")
    public Chat findChatByDoctorAndPacientId(@RequestParam String doctor_id, @RequestParam String pacient_id) {
        return chatService.findChatByDoctorAndPacient(Long.parseLong(doctor_id), Long.parseLong(pacient_id));
    }


    @PostMapping("/api/chat")
    public Chat createChat(@RequestBody Chat chat) {
        return chatService.createChat(chat);
    }

    @PostMapping("/api/message")
    public Message createMessage(@RequestBody Message message) {
        return chatService.createMessage(message);
    }

}
