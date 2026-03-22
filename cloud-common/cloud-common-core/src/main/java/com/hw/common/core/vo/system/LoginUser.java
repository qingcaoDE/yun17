package com.hw.common.core.vo.system;

import com.alibaba.fastjson2.annotation.JSONType;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Description (登录用户token记录)
 * @PackageName com.hw.core.entity.system
 * @Classname LoginUser
 * @Author hewen
 * @Date 2023/5/10 9:49
 */
@Data
@JSONType(alphabetic = false)
public class LoginUser implements Serializable {

	private static final long serialVersionUID = 6688737216205831164L;

	/**
	 * 用户 ID
	 */
	private String id;

	/**
	 * token
	 */
	private String token;

	/**
	 * ip地址
	 */
	private String ipAddr;

	/**
	 * 密码
	 */
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String loginPassword;

	/**
	 * 用户名
	 */
	private String loginName;

	private String merchantsId;

	/**
	 * 平台类型 0、商户端 1、平台 2、厂家端
	 */
	private Integer platformType;

	/**
	 * 状态  0:不可用 冻结，1：可用，2：删除
	 */
	private Integer status;

	/**
	 *  账号类型 1、直营账号  2代理商 3、普通商户 10 车辆厂家 11、中控厂家
	 */
	private Integer merchantsAccountType;

	/**
	 * 类型 0：普通员工，1：管理员 区分是主账号还是子账号
	 */
	private Integer type;

	/**
	 * 姓名
	 */
	private String name;

	/**
	 * 联系电话
	 */
	private String phone;

	/**
	 * 头像地址
	 */
	private String headAddress;

	/**
	 * 微信id
	 */
	private String openId;

	/**
	 * 支付宝ID
	 */
	private String aliUserId;

	/**
	 * 证
	 */
	private String idCard;

	/**
	 * 权限列表
	 */
	private List<String> permissions;

	/**
	 * 角色列表
	 */
	private List<String> roles;

}
