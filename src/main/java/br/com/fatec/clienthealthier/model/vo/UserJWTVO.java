package br.com.fatec.clienthealthier.model.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserJWTVO {
    private String name;
    private String surname;
    private String email;
    private String token;
}
