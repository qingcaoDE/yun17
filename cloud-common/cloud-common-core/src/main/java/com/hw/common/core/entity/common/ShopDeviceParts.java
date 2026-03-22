package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

/**
 * @Description 配件列表
 * @PackageName com.hw.core.entity.shop;
 * @Classname ShopDeviceParts 
 * @Author dxy
 * @Date 2023-12-26 03:37 
 */
@Data
@TableName("t_shop_device_parts")
public class ShopDeviceParts implements Serializable {

	private static final long serialVersionUID = 8597536318414471240L;

	/**
	 * 状态1正常， 2删除
	 */
	public static final Integer STATUS_OK = 1;
	public static final Integer STATUS_DEL = 2;

	/**
	 * id
	 */
   	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 商户id
	 */
   	@TableField("merchants_id")
	private Long merchantsId;

	/**
	 * 配件名称
	 */
   	@TableField("parts_name")
	private String partsName;

	/**
	 * 配件类型id
	 */
   	@TableField("parts_type_id")
	private Long partsTypeId;

	/**
	 * 配件品牌id
	 */
   	@TableField("parts_brand_id")
	private Long partsBrandId;

	/**
	 * 配件详情
	 */
   	@TableField("info")
	private String info;

	/**
	 * 状态1正常， 2删除
	 */
   	@TableField("status")
	private Integer status;

	/**
	 * 1配件， 2骑手装备
	 */
   	@TableField("type")
	private Integer type;

	/**
	 * 状态1上线， 2下线
	 */
   	@TableField("on_off_line")
	private Integer onOffLine;

	/**
	 * 权重
	 */
   	@TableField("proportion")
	private Integer proportion;

	/**
	 * 创建时间
	 */
   	@TableField("create_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	/**
	 * 更新时间
	 */
   	@TableField("update_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date updateTime;

	/**
	 * 操作人员
	 */
   	@TableField("operator_id")
	private Long operatorId;

}
