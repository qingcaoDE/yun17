package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @Description (用户商户联合表)
 * @PackageName com.hw.entity.system.vo;
 * @Classname UnSuserMerchants 
 * @Author hewen
 * @Date 2022-12-03 11:19 
 */
@Data
@TableName("t_un_suser_merchants")
public class UnSuserMerchants implements Serializable {

	private static final long serialVersionUID = 8625859719999480638L;

	/**
	 * 用户id
	 */
   	@TableField("user_id")
	private Long userId;

	/**
	 * 商户id
	 */
   	@TableField("merchants_id")
	private Long merchantsId;

}
