package com.adz.adzimpression.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResourceAlreadyExistsException extends RuntimeException {

    private int status;
    private String message;
}
