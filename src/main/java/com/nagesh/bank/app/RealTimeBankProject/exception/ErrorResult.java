package com.nagesh.bank.app.RealTimeBankProject.exception;

public class ErrorResult {

    private int statuscode;

    public ErrorResult(int statusCode, String reason) {
        this.statuscode = statusCode;
        this.reason = reason;
    }

    public int getStatuscode() {
        return statuscode;
    }

    public void setStatuscode(int statuscode) {
        this.statuscode = statuscode;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    private String reason;
}
