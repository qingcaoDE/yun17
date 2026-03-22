package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @Description (用户商户类型联合表)
 * @PackageName com.hw.entity.system;
 * @Classname UnSuserMtype 
 * @Author hewen
 * @Date 2022-12-01 10:48 
 */
@Data
@TableName("t_un_suser_mtype")
public class UnSuserMtype implements Serializable {

	private static final long serialVersionUID = 5799862586460022648L;

	/**
	 * 用户id
	 */
   	@TableField("user_id")
	private Long userId;

	/**
	 * 商户类型 1、直营账号  2代理商 3、普通商户 10 车辆厂家 11、中控厂家
	 *
	 */
   	@TableField("merchant_type")
	private Integer merchantType;

}
