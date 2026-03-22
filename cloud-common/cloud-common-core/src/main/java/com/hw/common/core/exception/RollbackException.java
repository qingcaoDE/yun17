package com.hw.common.core.exception;

/**
 * @Description (回滚异常处理)
 * @PackageName com.hw.exception
 * @Classname RollbackException
 * @Author hewen
 * @Date 2022/11/29 11:51
 */
public class RollbackException extends RuntimeException {

    private static final long serialVersionUID = 8796453857816460381L;

    private String msg;

    private String code;

    public RollbackException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public RollbackException(String msg, Throwable e) {
        super(msg, e);
        this.msg = msg;
    }

    public RollbackException(String msg, String code) {
        super(msg);
        this.msg = msg;
        this.code = code;
    }

    public RollbackException(String msg, String code, Throwable e) {
        super(msg, e);
        this.msg = msg;
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }


}