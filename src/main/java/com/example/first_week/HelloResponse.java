package com.example.first_week;

public class HelloResponse {
    private String message;
    private int code;

    public HelloResponse(String message, int code) {
        this.message = message;
        this.code = code;
    }

    public String getMessage() { return message; }
    public int getCode() { return code; }
}
