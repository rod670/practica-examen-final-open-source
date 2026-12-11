package com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects;

import lombok.Getter;

@Getter
public class Result<T> {
    private final boolean success;
    private final T data;
    private final String errorCode;
    private final String message;

    private Result(boolean success, T data, String errorCode, String message) {
        this.success = success;
        this.data = data;
        this.errorCode = errorCode;
        this.message = message;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(true, data, null, null);
    }

    public static <T> Result<T> failure(String errorCode, String message) {
        return new Result<>(false, null, errorCode, message);
    }
}