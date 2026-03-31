package com.example.jwt_test.CustomErrour;

import lombok.Getter;

import java.util.List;
@Getter
public class GlobalResponce<T> {

    public   record  ErrorItem (String message){}

    private String status;
    private T data ;
    private  List<ErrorItem> error;

    public GlobalResponce(T data){
        this.data = data;
        this.error = null;
        this.status = "success";
    }

    public GlobalResponce(  List<ErrorItem> error){
        this.error = error;
        this.status = "error";
        this.data = null;
    }

}
