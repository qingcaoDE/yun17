package com.hw.common.core.vo.order;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hw.common.core.entity.common.UserDeviceRecord;
import lombok.Data;

import java.util.Date;

//欠费
@Data
public class ArrearsVO {

	public static final int BINDING_STATUS_YES = 1;

	public static final int BINDING_STATUS_NO = 0;

	private String userName;

	private String userPhone;

	/**
	 * 金额 分
	 */
	private Long payMoney;

	private Long merchantsPk;

	//0 all  1 损耗 2 逾期 3 分期 4 租金 5 违章 6 违章服务费 7、寻车
	private Integer itemType;

	private Long itemId;

	private String deviceSn;

	private String labelName;

	private String merchantsName;

	/**
	 * 金额（元）
	 */
	private String payMoneyStr;

	/**
	 * 使用状态
	 */
	private Integer useStatus;

	/**
	 * 车辆状态
	 */
	private Integer deviceStatus;

	/**
	 * 还电池状态 1、未还 2、已还
	 */
	private Integer batteryReturn;

	/**
	 * 解绑车辆状态 0、未解绑 1、已解绑
	 */
	private Integer bindingStatus;

	/**
	 * 业务员id
	 */
	private Long salesmanId;

	/**
	 * 业务员
	 */
	private String salesman;

	/**
	 * 责任人
	 */
	private String holderName;

	/**
	 * 逾期天数
	 */
	private Integer day;

	/**
	 * 订单
	 */
	private Long orderPk;

	/**
	 * 套餐名称
	 */
	private String packageName;

	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date createTime;

	//0不免单  1 免单
	private Integer freeStatus;

	/**
	 * 用户id
	 */
	private Long userPk;

	/**
	 * 支付类型 1：支付宝,  2: 微信
	 */
	private Integer payType;

	/**
	 * 紧急联系人
	 */
	private String emergencyContacts;

	public Integer getBindingStatus() {
		if (bindingStatus != null) {
			if (bindingStatus == UserDeviceRecord.USE_STATUS_UNBIND ||
					bindingStatus == UserDeviceRecord.USE_STATUS_REVERT) {
				return BINDING_STATUS_YES;
			}
		}
		return BINDING_STATUS_NO;
	}

}
