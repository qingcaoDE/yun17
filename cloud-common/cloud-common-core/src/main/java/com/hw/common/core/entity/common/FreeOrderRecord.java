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
 * @Description 免押记录
 * @PackageName com.hw.core.entity.order;
 * @Classname FreeOrderRecord 
 * @Author dxy
 * @Date 2023-09-12 02:25 
 */
@Data
@TableName("t_free_order_record")
public class FreeOrderRecord implements Serializable {

	private static final long serialVersionUID = 6954126494756760637L;

   	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 商户id
	 */
   	@TableField("merchants_pk")
	private Long merchantsPk;

	/**
	 * 用户id
	 */
   	@TableField("user_pk")
	private Long userPk;

	/**
	 * 车辆id
	 */
   	@TableField("device_pk")
	private Long devicePk;

	/**
	 * 电池id
	 */
   	@TableField("battery_pk")
	private Long batteryPk;

	/**
	 * 电池id
	 */
   	@TableField("balance")
	private Long balance;

	/**
	 * 订单状态，1 未解绑， 2已解绑
	 */
   	@TableField("order_status")
	private Integer orderStatus;

	/**
	 * 订单类型，1 车辆， 2电池
	 */
   	@TableField("use_type")
	private Integer useType;

	/**
	 * 免单类型，1 损耗 2 逾期 3 分期 4 租金 5 违章罚款金额 6 处理违章服务费 7 寻车费
	 */
   	@TableField("item_type")
	private Integer itemType;

	/**
	 * 订单编号
	 */
   	@TableField("order_pk")
	private Long orderPk;

	/**
	 * 逾期天数
	 */
   	@TableField("days")
	private Integer days;

	/**
	 * 关联id
	 */
   	@TableField("item_pk")
	private Long itemPk;

	/**
	 * 业务员id
	 */
   	@TableField("salesman")
	private Long salesman;

	/**
	 * 产生费用时间
	 */
   	@TableField("expense_incurred_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date expenseIncurredTime;

	/**
	 * 免单时间
	 */
   	@TableField("free_order_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date freeOrderTime;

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
	private Long operator;

	/**
	 * 解绑原因
	 */
	private String reason;

}
