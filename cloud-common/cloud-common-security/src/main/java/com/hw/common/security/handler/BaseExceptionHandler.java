package com.hw.common.security.handler;

import com.hw.common.core.exception.*;
import com.hw.common.core.web.entity.Response;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import java.util.List;
import java.util.Set;

/**
 * @author Administrator
 * @title: BaseExceptionHandler
 * @projectName hwBicycle
 * @Description
 * @date 2021/2/21 00210:53
 */
@Slf4j
@Order
@RestControllerAdvice
public class BaseExceptionHandler {

	/**
	 * 全局异常
	 * @param e
	 * @return
	 */
	@ExceptionHandler(value = Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Response handleException(Exception e) {
		log.error("系统内部异常，异常信息", e);
		return Response.error("系统内部异常");
	}

	/**
	 * 数据回滚异常
	 * @param e
	 * @return
	 */
	@ExceptionHandler(value = RollbackException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Response handleRollbackException(RollbackException e) {
		log.error("RollbackException:数据回滚 " + e);
		return Response.error(e.getMessage());
	}

//    @ExceptionHandler(value = MethodArgumentNotValidException.class)
//    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
//    public MyResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
//        //小伙子 能进这个异常捕获证明一定存在错误 最好是获取最后一条的错误信息
//        ObjectError objectError = e.getBindingResult().getAllErrors().get(e.getBindingResult().getErrorCount() - 1);
//        return MyResponse.error(objectError.getDefaultMessage());
//    }

	/**
	 * 非法参数异常
	 * @param e
	 * @return
	 */
	@ExceptionHandler(value = IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Response handleIllegalArgumentException(IllegalArgumentException e) {
		log.error("非法参数异常，异常信息", e);
		return Response.error(e.getMessage());
	}

	/**
	 * 登录异常
	 * @param e
	 * @return
	 */
	@ExceptionHandler(value = AuthException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Response handlehwAuthException(AuthException e) {
		log.error("系统错误", e);
		return Response.error(e.getMessage());
	}

	/**
	 * 权限异常
	 * @param e
	 * @return
	 */
	@ExceptionHandler(value = PreAuthorizeException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Response handlehwPreAuthorizeException(PreAuthorizeException e) {
		return Response.error(e.getMessage());
	}

	@ExceptionHandler(value = RRException.class)
	@ResponseStatus(HttpStatus.OK)
	public Response handlehwAuthException(RRException e) {
		log.error("系统错误", e.getCode(), e.getMsg());
		return new Response(Integer.parseInt(e.getCode()),e.getMsg());
	}

	/**
	 * @title: 自定义异常
	 * @Description
	 * @author: Administrator
	 * @date: 2021/2/21 0021 22:22
	 */
	@ExceptionHandler(value = MyException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Response handleException(MyException e) {
		log.error("系统错误", e);
		return Response.error(e.getMessage());
	}

	/**
	 * @title: BaseExceptionHandler
	 * @projectName: BaseExceptionHandler
	 * @description: 统一处理请求参数校验(普通传参)
	 * @author: Administrator
	 * @date: 2021/2/23 0023 21:58
	 */
	@ExceptionHandler(value = ConstraintViolationException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Response handleConstraintViolationException(ConstraintViolationException e) {
		StringBuilder message = new StringBuilder();
		Set<ConstraintViolation<?>> violations = e.getConstraintViolations();
		for (ConstraintViolation<?> violation : violations) {
			Path path = violation.getPropertyPath();
			String[] pathArr = StringUtils.splitByWholeSeparatorPreserveAllTokens(path.toString(), ".");
			message.append(pathArr[1]).append(violation.getMessage()).append(",");
		}
		message = new StringBuilder(message.substring(0, message.length() - 1));
		return Response.error(message.toString());
	}

	/**
	 * @title: BaseExceptionHandler
	 * @projectName: BaseExceptionHandler
	 * @description: 统一处理请求参数校验(实体对象传参)
	 * @author: Administrator
	 * @date: 2021/2/23 0023 21:59
	 */
	@ExceptionHandler(BindException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Response handleBindException(BindException e) {
		StringBuilder message = new StringBuilder();
		List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
		for (FieldError error : fieldErrors) {
			message.append(error.getField()).append(error.getDefaultMessage()).append(",");
		}
		message = new StringBuilder(message.substring(0, message.length() - 1));
		return Response.error(message.toString());
	}

}
