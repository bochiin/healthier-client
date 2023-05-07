package br.com.fatec.clienthealthier.advices.exceptions;


public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException() {
        super("Não foi possivel encontrar o usuário, verifique o email/senha.");
    }
}
