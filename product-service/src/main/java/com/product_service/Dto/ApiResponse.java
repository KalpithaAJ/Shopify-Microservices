package com.product_service.Dto;

public class ApiResponse <T>{
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    private int status;

    public T getData() {
        return Data;
    }

    public void setData(T data) {
        Data = data;
    }

    private T Data;
}
