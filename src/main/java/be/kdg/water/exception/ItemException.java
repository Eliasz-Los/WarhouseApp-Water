package be.kdg.water.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ItemException extends RuntimeException{
    public ItemException(String description) {
        super(description);
    }
}
