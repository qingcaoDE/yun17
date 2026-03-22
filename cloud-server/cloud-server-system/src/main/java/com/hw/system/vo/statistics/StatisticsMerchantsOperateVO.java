package com.hw.system.vo.statistics;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description 商户运营统计vo
 * @PackageName com.hw.system.vo.statistics
 * @Classname StatisticsMerchantsOperateVO
 * @Author hewen
 * @Date 2023/8/25 10:03
 */
@Data
@ExcelIgnoreUnannotated
public class StatisticsMerchantsOperateVO implements Serializable {

	private static final long serialVersionUID = 4056465909851339188L;

	private Long id;

	/**
	 * 商户id
	 */
	private Long merchantsId;

	/**
	 * 创建时间
	 */
	@ColumnWidth(17)
	@ExcelProperty({"统计维度", "日期"})
	@DateTimeFormat("yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	@ExcelProperty({"统计维度", "商户"})
	private String merchantsName;

	//商户类型 0、平台  1、直营账号  2、代理商 3、普通商户 10 车辆厂家 11、中控厂家
	private Integer merchantsType;

	@ExcelProperty({"统计维度", "商户类型"})
	private String merchantsTypeName;

	/**
	 * 业务员
	 */
	private Long salesman;

	@ExcelProperty({"统计维度", "业务员"})
	private String salesmanName;

	/**
	 * 时间数字
	 */
	private Integer endDay;

	/**
	 * 新租数
	 */
	@ExcelProperty({"车辆统计", "租赁", "新租数"})
	private Integer rentNew;

	/**
	 * 退租数
	 */
	@ExcelProperty({"车辆统计", "租赁", "退租数"})
	private Integer rentOut;

	/**
	 * 在租车辆数
	 */
	@ExcelProperty({"车辆统计", "租赁", "在租车辆数"})
	private Integer rent;

	/**
	 * 新增以租代购数
	 */
	@ExcelProperty({"车辆统计", "以租代购", "新增以租代购数"})
	private Integer stagesNew;

	/**
	 * 以租代购退租数
	 */
	@ExcelProperty({"车辆统计", "以租代购", "以租代购退租数"})
	private Integer stagesOut;

	/**
	 * 在以租代购总数
	 */
	@ExcelProperty({"车辆统计", "以租代购", "在以租代购总数"})
	private Integer stages;

	/**
	 * 新增销售数
	 */
	@ExcelProperty({"车辆统计", "销售数", "新增销售数"})
	private Integer sellNew;

	/**
	 * 总销售数
	 */
	@ExcelProperty({"车辆统计", "销售数", "总销售数"})
	private Integer sell;

	/**
	 * 新增丢失数
	 */
	@ExcelProperty({"车辆统计", "丢失数", "新增丢失数"})
	private Integer loseNew;

	/**
	 * 总丢失数
	 */
	@ExcelProperty({"车辆统计", "丢失数", "总丢失数"})
	private Integer lose;

	/**
	 * 新增报废车辆数
	 */
	@ExcelProperty({"车辆统计", "报废", "新增报废车辆数"})
	private Integer scrapNew;

	/**
	 * 总报废车辆数
	 */
	@ExcelProperty({"车辆统计", "报废", "总报废车辆数"})
	private Integer scrap;

	/**
	 * 闲置数
	 */
	@ExcelProperty({"车辆统计", "闲置数", "闲置数"})
	private Integer free;

	/**
	 * 当天外调车辆数
	 */
	@ExcelProperty({"车辆统计", "外调车辆数", "当天外调车辆数"})
	private Integer allotNew;

	/**
	 * 总外调车辆数
	 */
	@ExcelProperty({"车辆统计", "外调车辆数", "总外调车辆数"})
	private Integer allot;

	/**
	 * 新增待盘点数
	 */
	@ExcelProperty({"车辆统计", "待盘点车辆数", "新增待盘点数"})
	private Integer checkNew;

	/**
	 * 已盘点数
	 */
	@ExcelProperty({"车辆统计", "待盘点车辆数", "已盘点数"})
	private Integer checkEnd;

	/**
	 * 总待盘点数
	 */
	@ExcelProperty({"车辆统计", "待盘点车辆数", "总待盘点数"})
	private Integer checkAll;

	/**
	 * 新增租车逾期数
	 */
	@ExcelProperty({"车辆统计", "租赁车辆逾期", "新增租车逾期数"})
	private Integer overdueRentNew;

	/**
	 * 处理租车逾期数
	 */
	@ExcelProperty({"车辆统计", "租赁车辆逾期", "处理租车逾期数"})
	private Integer overdueRentEnd;

	/**
	 * 现有租车逾期数
	 */
	@ExcelProperty({"车辆统计", "租赁车辆逾期", "现有租车逾期数"})
	private Integer overdueRent;

	/**
	 * 新增以租代购车逾期数
	 */
	@ExcelProperty({"车辆统计", "以租代购车辆逾期", "新增以租代购车逾期数"})
	private Integer overdueStagesNew;

	/**
	 * 处理以租代购车逾期数
	 */
	@ExcelProperty({"车辆统计", "以租代购车辆逾期", "处理以租代购车逾期数"})
	private Integer overdueStagesEnd;

	/**
	 * 现有以租代购车逾期数
	 */
	@ExcelProperty({"车辆统计", "以租代购车辆逾期", "现有以租代购车逾期数"})
	private Integer overdueStages;

	/**
	 * 新增欠费用户数
	 */
	@ExcelProperty({"车辆统计", "用户欠费", "新增欠费用户数"})
	private Integer arrearsNew;

	/**
	 * 处理欠费用户数
	 */
	@ExcelProperty({"车辆统计", "用户欠费", "处理欠费用户数"})
	private Integer arrearsEnd;

	/**
	 * 现有欠费用户数
	 */
	@ExcelProperty({"车辆统计", "用户欠费", "现有欠费用户数"})
	private Integer arrears;

	/**
	 * 电池新租数
	 */
	@ExcelProperty({"电池数", "租赁", "新租数"})
	private Integer batteryRentNew;

	/**
	 * 电池退租数
	 */
	@ExcelProperty({"电池数", "租赁", "退租数"})
	private Integer batteryRentOut;

	/**
	 * 电池在租数
	 */
	@ExcelProperty({"电池数", "租赁", "在租数"})
	private Integer batteryRent;

	/**
	 * 新增电池逾期数
	 */
	@ExcelProperty({"电池数", "逾期数", "逾期数"})
	private Integer batteryOverdueRentNew;

	/**
	 * 处理电池逾期数
	 */
	@ExcelProperty({"电池数", "逾期数", "处理逾期数"})
	private Integer batteryOverdueRentEnd;

	/**
	 * 现有电池逾期数
	 */
	@ExcelProperty({"电池数", "逾期数", "现有逾期总数"})
	private Integer batteryOverdueRent;

	/**
	 * 租金收入
	 */
	@ExcelProperty({"资金", "收入", "租金"})
	private BigDecimal rentIncome;

	/**
	 * 以租代购收入
	 */
	@ExcelProperty({"资金", "收入", "以租代购销售"})
	private BigDecimal fqFeeIncome;

	/**
	 * 全款购收入
	 */
	@ExcelProperty({"资金", "收入", "全款购销售"})
	private BigDecimal fullPaymentIncome;

	/**
	 * 商户保障服务
	 */
	@ExcelProperty({"资金", "收入", "商户保障服务"})
	private BigDecimal merchantServicesIncome;

	/**
	 * 损耗
	 */
	@ExcelProperty({"资金", "收入", "损耗"})
	private BigDecimal lossIncome;

	/**
	 * 押金
	 */
	@ExcelProperty({"资金", "收入", "押金"})
	private BigDecimal depositIncome;

	/**
	 * 还车尾款
	 */
	@ExcelProperty({"资金", "收入", "还车尾款"})
	private BigDecimal returnEndIncome;

	/**
	 * 寻车费
	 */
	@ExcelProperty({"资金", "收入", "寻车费"})
	private BigDecimal findMoneyIncome;

	/**
	 * 充值
	 */
	@ExcelProperty({"资金", "收入", "充值"})
	private BigDecimal rechargeIncome;

	/**
	 * 用车逾期费
	 */
	@ExcelProperty({"资金", "收入", "用车逾期费"})
	private BigDecimal delayFeeIncome;

	/**
	 * 电池逾期费
	 */
	@ExcelProperty({"资金", "收入", "电池逾期费"})
	private BigDecimal batteryDelayFeeIncome;

	/**
	 * 违章处罚金额
	 */
	@ExcelProperty({"资金", "收入", "违章处罚金额"})
	private BigDecimal returnTrafficIncome;

	/**
	 * 处理违章服务
	 */
	@ExcelProperty({"资金", "收入", "处理违章服务"})
	private BigDecimal returnTrafficServiceIncome;

	/**
	 * 电池租金收入
	 */
	@ExcelProperty({"资金", "收入", "电池租金收入"})
	private BigDecimal batteryRentIncome;

	/**
	 * 还电池尾款收入
	 */
	@ExcelProperty({"资金", "收入", "还电池尾款收入"})
	private BigDecimal returnBatteryEndIncome;

	/**
	 * 配件收入
	 */
	@ExcelProperty(value = {"资金", "收入","配件收入"})
	private BigDecimal partsIncome;

	/**
	 * 骑手装备收入
	 */
	@ExcelProperty(value = {"资金", "收入","骑手装备收入"})
	private BigDecimal partsEquipmentIncome;

	/**
	 * 电话卡分销佣金收入
	 */
	@ExcelProperty(value = {"资金", "收入","电话卡分销佣金收入"})
	private BigDecimal phoneCardDistributionIncome;

	/**
	 * 用户自定义缴费收入
	 */
	@ExcelProperty(value = {"资金", "收入","用户自定义缴费收入"})
	private BigDecimal userDefinedIncome;

	/**
	 * 电话卡推广佣金支出
	 */
	@ExcelProperty({"资金", "支出", "电话卡推广佣金支出"})
	private BigDecimal phoneCardGeneralizationExpenditure;

	/**
	 * 配件支出
	 */
	@ExcelProperty({"资金", "支出", "配件支出"})
	private BigDecimal partsExpenditure;

	/**
	 * 骑手装备支出
	 */
	@ExcelProperty({"资金", "支出", "骑手装备支出"})
	private BigDecimal partsEquipmentExpenditure;

	/**
	 * 退押金支出
	 */
	@ExcelProperty({"资金", "支出", "退押金"})
	private BigDecimal depositExpenditure;

	/**
	 * 用车分润支出
	 */
	@ExcelProperty({"资金", "支出", "用车分润"})
	private BigDecimal shareExpenditure;

	/**
	 * 退租金支出
	 */
	@ExcelProperty({"资金", "支出", "退租金"})
	private BigDecimal longRentExpenditure;

	/**
	 * 技术服务费支出
	 */
	@ExcelProperty({"资金", "支出", "技术服务费"})
	private BigDecimal serviceChargeExpenditure;

	/**
	 * 取车佣金支出
	 */
	@ExcelProperty({"资金", "支出", "取车佣金"})
	private BigDecimal channelGetExpenditure;

	/**
	 * 电池佣金支出
	 */
	@ExcelProperty({"资金", "支出", "电池提报佣金"})
	private BigDecimal batteryCommissionExpenditure;

	/**
	 * 推荐有奖支出
	 */
	@ExcelProperty({"资金", "支出", "推荐有奖支出"})
	private BigDecimal recommendExpenditure;

	/**
	 * 电池分润支出
	 */
	@ExcelProperty({"资金", "支出", "电池分润支出"})
	private BigDecimal batteryShareExpenditure;

	/**
	 * 提现支出
	 */
	@ExcelProperty({"资金", "支出", "提现"})
	private BigDecimal withdrawalExpenditure;

	/**
	 * 结算金额
	 */
	@ExcelProperty({"资金", "结算金额", "结算金额"})
	private BigDecimal settlementMoney;

	/**
	 * 新增有效合作伙伴（30天内有成功推荐）
	 */
	@ExcelProperty({"合作伙伴", "数据统计", "新增有效合作伙伴（30天内有成功推荐）"})
	private Integer cooperationPartnerNew;

	/**
	 * 失效合作伙伴
	 */
	@ExcelProperty({"合作伙伴", "数据统计", "失效合作伙伴"})
	private Integer cooperationPartnerOut;

	/**
	 * 总合作伙伴
	 */
	@ExcelProperty({"合作伙伴", "数据统计", "总合作伙伴"})
	private Integer cooperationPartner;

	/**
	 * 未超时进行中
	 */
	@ExcelProperty({"工单", "进行中", "未超时进行中"})
	private Integer workOrderIng;

	/**
	 * 延期进行中
	 */
	@ExcelProperty({"工单", "进行中", "延期进行中"})
	private Integer workOrderTimeoutIng;

	/**
	 * 正常完成
	 */
	@ExcelProperty({"工单", "结果统计", "正常完成"})
	private Integer workOrderFinish;

	/**
	 * 超时完成
	 */
	@ExcelProperty({"工单", "结果统计", "超时完成"})
	private Integer workOrderFinishTimeout;

	/**
	 * 结束，未完成
	 */
	@ExcelProperty({"工单", "结果统计", "结束，未完成"})
	private Integer workOrderEndNotFinish;

	/**
	 * 所有工单数
	 */
	private Integer workOrderAll;

	/**
	 * 完成率
	 */
	@ExcelProperty({"工单", "结果统计", "完成率"})
	private String workOrderFinishRate;

}
