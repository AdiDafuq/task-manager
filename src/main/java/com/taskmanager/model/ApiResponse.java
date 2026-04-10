package com.taskmanager.model;


public class ApiResponse<T> {

    private boolean success;
    private T data;
    private String message;
    private String error;

    // Success with data
    public static <T> ApiResponse<T> success(T data, String message) {
    ApiResponse<T> res = new ApiResponse<>();
    res.success = true;
    res.data = data;
    res.message = message;
    return res;
}

    // Error
    public static <T> ApiResponse<T> error(String error) {
        ApiResponse<T> res = new ApiResponse<>();
        res.success = false;
        res.error = error;
        return res;
    }

    // Getters
    public boolean isSuccess() { return success; }
    public T getData() { return data; }
    public String getMessage() { return message; }
    public String getError() { return error; }
}
