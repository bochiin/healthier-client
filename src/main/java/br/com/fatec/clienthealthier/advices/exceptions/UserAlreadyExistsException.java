package br.com.fatec.clienthealthier.advices.exceptions;

public class UserAlreadyExistsException extends RuntimeException{

    public UserAlreadyExistsException() {
        super("Email já cadastrado.");
    }
}
