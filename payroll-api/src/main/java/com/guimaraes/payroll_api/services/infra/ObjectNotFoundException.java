package com.guimaraes.payroll_api.services.infra;


public class ObjectNotFoundException extends RuntimeException{

    public ObjectNotFoundException(String message) {
        super(message);
    }
}
