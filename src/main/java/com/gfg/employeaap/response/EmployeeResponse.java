package com.gfg.employeaap.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeResponse {
    
    private boolean success;
    private String message;
    private Object data;
    private List<String> errors;
    private long timestamp;
    
    // Default constructor
    public EmployeeResponse() {
        this.timestamp = System.currentTimeMillis();
    }
    
    // Constructor for successful response with data
    public EmployeeResponse(boolean success, String message, Object data) {
        this();
        this.success = success;
        this.message = message;
        this.data = data;
    }
    
    // Constructor for error response
    public EmployeeResponse(boolean success, String message, List<String> errors) {
        this();
        this.success = success;
        this.message = message;
        this.errors = errors;
    }
    
    // Static methods for common response types
    public static EmployeeResponse success(String message, Object data) {
        return new EmployeeResponse(true, message, data);
    }
    
    public static EmployeeResponse success(String message) {
        return new EmployeeResponse(true, message, null);
    }
    
    public static EmployeeResponse error(String message) {
        return new EmployeeResponse(false, message, (Object) null);
    }
    
    public static EmployeeResponse error(String message, List<String> errors) {
        return new EmployeeResponse(false, message, errors);
    }
    
    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public Object getData() {
        return data;
    }
    
    public void setData(Object data) {
        this.data = data;
    }
    
    public List<String> getErrors() {
        return errors;
    }
    
    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
    
    @Override
    public String toString() {
        return "EmployeeResponse{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", data=" + data +
                ", errors=" + errors +
                ", timestamp=" + timestamp +
                '}';
    }
}