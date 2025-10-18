package com.pxy.exception;

//验证码错误异常
public class CodeRrrorException extends BaseException{
    public CodeRrrorException() {}
    public CodeRrrorException(String message){
        super(message);
    }
}
