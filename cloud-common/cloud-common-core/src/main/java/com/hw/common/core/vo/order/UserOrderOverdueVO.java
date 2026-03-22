package com.hw.common.core.vo.order;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * description: 逾期vo
 * author:dyx
 * date:2023/8/2 11:27
 **/
@Data
@ExcelIgnoreUnannotated
public class UserOrderOverdueVO implements Serializable {

	private static final long serialVersionUID = 3146885353359814554L;

	private Long id;

	/**
	 * 商户id
	 */
	private Long merchantsPk;

	/**
	 * 订单id
	 */
	private Long orderPk;

	/**
	 * 用户id
	 */
	private Long userPk;

	/**
	 * 车辆id
	 */
	private Long devicePk;

	/**
	 * 商户名称
	 */
	@ExcelProperty("商户名称")
	private String merchantsName;

	/**
	 * 套餐名称
	 */
	@ExcelProperty("套餐名称")
	private String packageName;

	/**
	 * 车辆id
	 */
	@ExcelProperty("车辆编号")
	private String deviceSn;

	@ExcelProperty("套餐类型")
	private String packageTypeName;

	/**
	 * 逾期天数
	 */
	@ExcelProperty("逾期天数")
	private Integer days;

	/**
	 * 用户姓名
	 */
	@ExcelProperty("用户姓名")
	private String username;

	/**
	 * 手机号码
	 */
	@ExcelProperty("手机号码")
	private String userPhone;

	@ExcelProperty("身份证")
	private String idCard;

	/**
	 * 1 车辆 2 电池
	 */
	private Integer useType;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	/**
	 * 套餐类型
	 */
	private Integer packageType;

	/**
	 * 业务员
	 */
	private Long salesman;

}
