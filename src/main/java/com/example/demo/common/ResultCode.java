// ResultCode.java
package com.example.demo.common;

public enum ResultCode {
    USER_HAS_EXISTED(400, "用户名已存在"),
    USER_NOT_EXIST(401, "用户不存在"),
    PASSWORD_ERROR(402, "密码错误");

    private int code;
    private String msg;

    ResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() { return code; }
    public String getMsg() { return msg; }
}