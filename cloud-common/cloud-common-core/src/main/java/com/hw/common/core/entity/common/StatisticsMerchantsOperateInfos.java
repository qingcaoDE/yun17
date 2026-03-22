package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import java.util.Date;

/**
 * @Description TODO(鎻忚堪) 
 * @PackageName com.hw.core.entity.statistics;
 * @Classname StatisticsMerchantsOperateInfos 
 * @Author dxy
 * @Date 2023-08-23 10:48 
 */
@Data
@TableName("t_statistics_merchants_operate_infos")
public class StatisticsMerchantsOperateInfos implements Serializable {

	private static final long serialVersionUID = 3358990284468521305L;

   	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 商户id
	 */
   	@TableField("merchants_id")
	private Long merchantsId;

	/**
	 * 业务员
	 */
   	@TableField("salesman")
	private Long salesman;

	/**
	 * 创建时间
	 */
   	@TableField("create_time")
	private Date createTime;

	/**
	 * 时间数字
	 */
   	@TableField("end_day")
	private Integer endDay;

	/**
	 * 新租数
	 */
   	@TableField("rent_new_ids")
	private String rentNewIds;

	/**
	 * 退租数
	 */
   	@TableField("rent_out_ids")
	private String rentOutIds;

	/**
	 * 新增以租代购数
	 */
   	@TableField("stages_new_ids")
	private String stagesNewIds;

	/**
	 * 以租代购退租数
	 */
   	@TableField("stages_out_ids")
	private String stagesOutIds;

	/**
	 * 新增销售数
	 */
   	@TableField("sell_new_ids")
	private String sellNewIds;

	/**
	 * 新增丢失数
	 */
   	@TableField("lose_new_ids")
	private String loseNewIds;

	/**
	 * 新增报废车辆数
	 */
   	@TableField("scrap_new_ids")
	private String scrapNewIds;

	/**
	 * 总报废车辆数
	 */
   	@TableField("scrap_ids")
	private String scrapIds;

	/**
	 * 闲置数
	 */
   	@TableField("free_ids")
	private String freeIds;

	/**
	 * 电池新租数
	 */
   	@TableField("battery_rent_new_ids")
	private String batteryRentNewIds;

	/**
	 * 电池退租数
	 */
   	@TableField("battery_rent_out_ids")
	private String batteryRentOutIds;

	/**
	 * 租金收入
	 */
   	@TableField("rent_income_ids")
	private String rentIncomeIds;

	/**
	 * 以租代购收入
	 */
   	@TableField("fq_fee_income_ids")
	private String fqFeeIncomeIds;

	/**
	 * 全款购收入
	 */
   	@TableField("full_payment_income_ids")
	private String fullPaymentIncomeIds;

	/**
	 * 商户保障服务
	 */
   	@TableField("merchant_services_income_ids")
	private String merchantServicesIncomeIds;

	/**
	 * 损耗
	 */
   	@TableField("loss_income_ids")
	private String lossIncomeIds;

	/**
	 * 押金
	 */
   	@TableField("deposit_income_ids")
	private String depositIncomeIds;

	/**
	 * 还车尾款
	 */
   	@TableField("return_end_income_ids")
	private String returnEndIncomeIds;

	/**
	 * 寻车费
	 */
   	@TableField("find_money_income_ids")
	private String findMoneyIncomeIds;

	/**
	 * 充值
	 */
   	@TableField("recharge_income_ids")
	private String rechargeIncomeIds;

	/**
	 * 用车逾期费
	 */
   	@TableField("delay_fee_income_ids")
	private String delayFeeIncomeIds;

	/**
	 * 电池逾期费
	 */
   	@TableField("battery_delay_fee_income_ids")
	private String batteryDelayFeeIncomeIds;

	/**
	 * 违章处罚金额
	 */
   	@TableField("return_traffic_income_ids")
	private String returnTrafficIncomeIds;

	/**
	 * 处理违章服务
	 */
   	@TableField("return_traffic_service_income_ids")
	private String returnTrafficServiceIncomeIds;

	/**
	 * 电池租金收入
	 */
   	@TableField("battery_rent_income_ids")
	private String batteryRentIncomeIds;

	/**
	 * 还电池尾款收入
	 */
   	@TableField("return_battery_end_income_ids")
	private String returnBatteryEndIncomeIds;

	/**
	 * 退押金支出
	 */
   	@TableField("deposit_expenditure_ids")
	private String depositExpenditureIds;

	/**
	 * 用车分润支出
	 */
   	@TableField("share_expenditure_ids")
	private String shareExpenditureIds;

	/**
	 * 取车佣金支出
	 */
   	@TableField("channel_get_expenditure_ids")
	private String channelGetExpenditureIds;

	/**
	 * 推荐有奖支出
	 */
   	@TableField("recommend_expenditure_ids")
	private String recommendExpenditureIds;

	/**
	 * 电池分润支出
	 */
   	@TableField("battery_share_expenditure_ids")
	private String batteryShareExpenditureIds;


	/**
	 * 新增有效合作伙伴
	 */
	@TableField("cooperation_partner_new_ids")
	private String cooperationPartnerNewIds;

	/**
	 * 失效合作伙伴
	 */
	@TableField("cooperation_partner_out_ids")
	private String cooperationPartnerOutIds;

	/**
	 * 总丢失数
	 */
	@TableField(exist = false)
	private String loseIds;

}
