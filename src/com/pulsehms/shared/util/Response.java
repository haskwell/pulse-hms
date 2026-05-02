package com.pulsehms.shared.util;

public class Response<T> {

    private final boolean success;
    private final String message;
    private final T data;

    public Response(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public boolean success(){
        return success;
    }

    public String message() {
        return message;
    }

    public T data() {
        return data;
    }

}
