package com.example.jwt_test.CustomErrour;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CustomError extends RuntimeException{
    private String message;
    private int code;

    public static CustomError Custom(String message, int code){
        return new CustomError( message , code );
    }
}
