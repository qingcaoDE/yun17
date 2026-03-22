package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Administrator
 * @version 1.0.0
 * @Description 道路救援
 */
@Data
@TableName("t_road_rescue")
public class RoadRescue implements Serializable {

	private static final long serialVersionUID = -20L;

	// 0:不可用，1：可用，2：删除
	public static final int STATUS_OK = 1;

	public static final int STATUS_DEL = 2;

	/**
	 * 用户 ID
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 车行id（t_merchants）
	 */
	@TableField(value = "merchants_id")
	private Long merchantsId;

	/**
	 * 运营商名称
	 */
	@TableField(value = "name")
	private String name;

	/**
	 * 维修人员
	 */
	@TableField(value = "contact")
	private String contact;

	/**
	 * 维修人员联系方式
	 */
	@TableField(value = "phone")
	private String phone;

	/**
	 * 阶段费用最小值， 分
	 */
	@TableField("stage_min")
	private Integer stageMin;

	/**
	 * 阶段费用最大值， 分
	 */
	@TableField("stage_max")
	private Integer stageMax;

	/**
	 * 上门服务费， 分
	 */
	@TableField("on_price")
	private Integer onPrice;

	/**
	 * 其它时段上门服务费， 分
	 */
	@TableField("other_price")
	private Integer otherPrice;

	/**
	 * 计时维修费用， 分
	 */
	@TableField("price_for_time")
	private Integer priceForTime;

	/**
	 * 状态  0:不可用，1：可用，2：删除
	 */
	@TableField("status")
	private Integer status;

	/**
	 * 创建时间
	 */
	@TableField("create_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	/**
	 * 操作人
	 */
	@TableField("operator_user")
	private Long operatorUser;

	/**
	 * 修改时间
	 */
	@TableField("update_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date updateTime;

	/**
	 * 服务开始实践
	 */
	@TableField("service_start_time")
	@JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
	private Date serviceStartTime;

	/**
	 * 服务结束时间
	 */
	@TableField("service_end_time")
	@JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
	private Date serviceEndTime;

	/**
	 * 服务介绍
	 */
	@TableField("service_describe")
	private String serviceDescribe;

	@TableField(exist = false)
	private String serviceStartTimeStr;

	@TableField(exist = false)
	private String serviceEndTimeStr;

}
