package com.hw.common.core.exception;

/**
 * @author Administrator
 * @title: MyException
 * @projectName hw_bicycle
 * @Description 
 * @date 2021/2/21 002122:13
 */
public class MyException extends Exception{

    private static final long serialVersionUID = -6916154462432027437L;

    public MyException(String message){
        super(message);
    }
}