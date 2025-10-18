package com.pxy.exception;

//自定义异常基类
public class BaseException extends RuntimeException {
  public BaseException(){
  }
    public BaseException(String message) {
        super(message);
    }
}
