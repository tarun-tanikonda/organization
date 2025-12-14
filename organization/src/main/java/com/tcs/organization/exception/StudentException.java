package com.tcs.organization.exception;

public class StudentException extends Exception{

    private static final long serialVersionUID = 1L;
    private final Integer errorCode;

    public StudentException (String message , Integer errorCode) {
        super(message);
        this.errorCode=errorCode;
    }

    public Integer getErrorCode(){
        return errorCode;
    }

}
