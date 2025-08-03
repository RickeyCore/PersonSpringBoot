package com.example.demo.exceptions;

import java.time.ZonedDateTime;
import java.util.List;



public class ApiError {

    private String message;
    private String path;
    private int statusCode;
    private ZonedDateTime date;
    private List<String> errors;

    public ApiError(String message, String path, int statusCode, ZonedDateTime  date, List<String> errors) {
        this.message = message;
        this.path = path;
        this.statusCode = statusCode;
        this.date = date;
        this.errors = errors;
    }
    public ApiError() {

    }
    public String getMessage() {
        return message;
    }

    public ZonedDateTime getDate() {
        return date;
    }

    public void setDate(ZonedDateTime date) {
        this.date = date;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }


    public void setErrors(List<String> errors) {
        this.errors = errors;
    }

    public String getPath() {
        return path;
    }

    public int getStatusCode() {
        return statusCode;
    }



    public List<String> getErrors() {
        return errors;
    }

    @Override
    public String toString() {
        return "ApiError{" +
                "message='" + message + '\'' +
                ", path='" + path + '\'' +
                ", status=" + statusCode +
                ", date=" + date +
                ", errors=" + errors +
                '}';
    }
}
