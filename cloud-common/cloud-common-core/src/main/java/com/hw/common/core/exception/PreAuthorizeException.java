package com.hw.common.core.exception;

/**
 * @Description (权限异常)
 * @PackageName com.hw.exception
 * @Classname PreAuthorizeException
 * @Author hewen
 * @Date 2023/1/14 14:28
 */
public class PreAuthorizeException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public PreAuthorizeException() {
    }

    public PreAuthorizeException(String message){
        super(message);
    }

}
