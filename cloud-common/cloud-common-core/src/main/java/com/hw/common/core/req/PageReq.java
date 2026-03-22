package com.hw.common.core.req;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description (基础分页参数)
 * @PackageName com.hw.core.req
 * @Classname PageReq
 * @Author hewen
 * @Date 2023/6/6 10:03
 */
@Data
public class PageReq implements Serializable {

	private static final long serialVersionUID = 8715617815817277628L;

	/**
	 * 页码
	 */
	private Integer pageNum = 1;

	/**
	 * 每页数量
	 */
	private Integer pageSize = 10;

}
