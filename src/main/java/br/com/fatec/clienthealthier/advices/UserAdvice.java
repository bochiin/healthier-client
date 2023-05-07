package br.com.fatec.clienthealthier.advices;

import br.com.fatec.clienthealthier.advices.exceptions.UserAlreadyExistsException;
import br.com.fatec.clienthealthier.advices.exceptions.UserNotFoundException;
import br.com.fatec.clienthealthier.advices.exceptions.UserValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class UserAdvice {

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    UserNotFoundException userNotFoundHandler(UserNotFoundException ex) {
        return ex;
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    UserAlreadyExistsException userAlreadyExistsException(UserAlreadyExistsException ex) {
        return ex;
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    UserValidationException userAlreadyExistsException(UserValidationException ex) {
        return ex;
    }

}
