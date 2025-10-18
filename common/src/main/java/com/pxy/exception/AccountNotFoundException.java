package com.pxy.exception;

//用户账号不存在
public class AccountNotFoundException extends BaseException{
    public AccountNotFoundException() {

    }
    public AccountNotFoundException(String message) {
        super(message);
    }
}
