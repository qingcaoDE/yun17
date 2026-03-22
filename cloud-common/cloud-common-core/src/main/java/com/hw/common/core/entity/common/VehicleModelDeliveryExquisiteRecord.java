package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import java.math.BigDecimal;

/**
 * @Description TODO(鎻忚堪) 
 * @PackageName com.hw.core.entity.config;
 * @Classname VehicleModelDeliveryExquisiteRecord 
 * @Author dxy
 * @Date 2023-11-11 09:50 
 */
@Data
@TableName("t_vehicle_model_delivery_exquisite_record")
public class VehicleModelDeliveryExquisiteRecord implements Serializable {

	private static final long serialVersionUID = 4465222528231643933L;

	/**
	 * 主键id
	 */
   	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 车行id（t_merchants）
	 */
   	@TableField("merchants_id")
	private Long merchantsId;

	/**
	 * 关联车型id
	 */
   	@TableField("vehicle_model_id")
	private Long vehicleModelId;

	/**
	 * 折旧比例：该值≥0和≤100
	 */
   	@TableField("depreciation_rate")
	private BigDecimal depreciationRate;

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

}
