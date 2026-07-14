package com.adz.adzimpression.exception;

import com.adz.adzimpression.model.ResourceType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class CustomAccessDeniedException extends RuntimeException{

    private int status;
    private ResourceType resourceType;
    private String message;
}
