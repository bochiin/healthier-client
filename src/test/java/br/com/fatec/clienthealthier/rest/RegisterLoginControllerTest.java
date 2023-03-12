package br.com.fatec.clienthealthier.rest;

import br.com.fatec.clienthealthier.ClienthealthierApplication;
import br.com.fatec.clienthealthier.advices.UserAdvice;
import br.com.fatec.clienthealthier.advices.UserNotFoundException;
import br.com.fatec.clienthealthier.model.User;
import br.com.fatec.clienthealthier.repository.UserRepository;
import br.com.fatec.clienthealthier.service.UserService;
import com.google.gson.Gson;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.client.match.MockRestRequestMatchers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

class RegisterLoginControllerTest {

    @InjectMocks
    private RegisterLoginController controller;

    @Mock
    private UserService userService;

    private MockMvc mockMvc;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);


        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new UserAdvice())
                .build();
    }

    @Test
    public void testSaveNewUser() throws Exception {
        User user = new User();
        user.setName("André");
        user.setSurname("Daniel");
        user.setEmail("andre.teste@gmail.com");
        user.setPassword("andre123");

        User persitedUser = new User();
        persitedUser.setId(1L);
        persitedUser.setName("André");
        persitedUser.setSurname("Daniel");
        persitedUser.setEmail("andre.teste@gmail.com");
        persitedUser.setPassword("andre123");

        Gson gson = new Gson();
        String json = gson.toJson(user);

        Mockito.when(userService.newUser(user)).thenReturn(persitedUser);

        String string = mockMvc.perform(MockMvcRequestBuilders.post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .characterEncoding(StandardCharsets.UTF_8))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn()
                .getResponse()
                .getContentAsString(StandardCharsets.UTF_8);

        User userReturned = gson.fromJson(string, User.class);

        assertEquals(persitedUser, userReturned);
    }

    @Test
    public void testFindByEmailAndPassword() throws Exception {
        String email = "andre.teste@gmail.com";
        String senha = "andre123";

        User user = new User();
        user.setName("André");
        user.setSurname("Daniel");
        user.setEmail(email);
        user.setPassword(senha);

        Mockito.when(userService.findUserByEmailAndPassword(email, senha)).thenReturn(user);

        Gson gson = new Gson();
        String json = gson.toJson(user);

        String response = mockMvc.perform(MockMvcRequestBuilders.post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn()
                .getResponse()
                .getContentAsString(StandardCharsets.UTF_8);


        User userReturned = gson.fromJson(response, User.class);

        assertEquals(user, userReturned);
    }

    @Test
    public void testFindByEmailAndPasswordNotFound() throws Exception {
        String email = "andre.teste@gmail.com";
        String senha = "andre123";

        User user = new User();
        user.setEmail(email);
        user.setPassword(senha);

        Mockito.when(userService.findUserByEmailAndPassword(email, senha)).thenReturn(null);

        Gson gson = new Gson();
        String json = gson.toJson(user);

        mockMvc.perform(MockMvcRequestBuilders.post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(result -> assertTrue(result.getResolvedException() instanceof UserNotFoundException))
                .andExpect(result -> assertEquals("Não foi possivel encontrar o usuário, verifique o email/senha.", result.getResolvedException().getMessage()));
    }
}