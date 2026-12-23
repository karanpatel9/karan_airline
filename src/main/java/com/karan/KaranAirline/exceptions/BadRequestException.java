package com.karan.KaranAirline.exceptions;

public class BadRequestException extends RuntimeException {

    public BadRequestException(String ex){
        super(ex);
    }
}
