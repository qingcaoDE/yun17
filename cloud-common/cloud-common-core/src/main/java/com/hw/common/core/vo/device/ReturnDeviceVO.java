package com.hw.common.core.vo.device;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hw.common.core.entity.common.LossGoods;
import com.hw.common.core.entity.common.ReturnDevice;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Description (ReturnDevicerVO)
 * @PackageName com.hw.entity.device.vo
 * @Classname ReturnDeviceVO
 * @Author hewen
 * @Date 2023/3/13 14:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ReturnDeviceVO extends ReturnDevice {

	private static final long serialVersionUID = 4908195721215381629L;

	/**
	 * 还车时应交金额
	 */
	private long needPayWhenReturnDevice;

	/**
	 * 还车后已交租金
	 */
	private long rentMoneyAfterReturn;

	/**
	 * 还车后已分期款
	 */
	private long buyMoneyAfterReturn;

	/**
	 * 还车后已交逾期费用
	 */
	private long arrearsMoneyAfterReturn;

	/**
	 * 还车后已交损耗
	 */
	private long lossMoneyAfterReturn;

	/**
	 * 还车后已交寻车费
	 */
	private long findMoneyAfterReturn;

	/**
	 * 代金券
	 */
	private long couponWhenReturn;

	/**
	 * 累计新触发代扣成功金额
	 */
	private long autoDeductionAfterReturn;

	/**
	 * 商户名称
	 */
	private String merchantsName;

	/**
	 * 取车点
	 */
	private String fetchSiteName;

	/**
	 * 还车点
	 */
	private String returnSiteName;

	/**
	 * 手机号
	 */
	private String phone;

	/**
	 * 骑手保单号
	 */
	private String userInsuranceNo;

	/**
	 * 推荐码
	 */
	private String invitationCode;

	/**
	 * 车辆保单号
	 */
	private String deviceInsuranceNo;

	/**
	 * item号
	 */
	private String item;

	/**
	 * 车架号
	 */
	private String frameSn;

	/**
	 * 还款期数  successPayCount/period
	 */
	private String repayment;

	/**
	 * 总费用
	 */
	private BigDecimal totalPrice;

	/**
	 * 是否购买平台保障服务
	 */
	private String haveSystemInsurance;

	/**
	 * 是否离线
	 */
	private String onLines;

	/**
	 * 下单渠道  1：支付宝，2：微信
	 */
	private String channel;

	/**
	 * 身份证与车牌号合照
	 */
	private transient String idCardPlateSnFile;

	/**
	 * 手持身份证站车后面拍照
	 */
	private transient String idCardDeviceFile;

	/**
	 * 身份证与车架号码
	 */
	private transient String idCardFrameSnFile;

	/**
	 * 承租人考试合格证明拍照
	 */
	private transient String idCardCertificateFile;

	/**
	 * 操作人姓名
	 */
	private String operatorName;

	/**
	 * 身份证号
	 */
	private String idCard;

	/**
	 * 套餐名称
	 */
	private String packageName;

	/**
	 * 下单时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date orderTime;

	/**
	 * 可退金额
	 */
	private Long needReturnMoney;

	/**
	 * 业务员id
	 */
	private Long salesman;

	/**
	 * 套餐类型  1：长租，2：短租，3：分期购，4：全款购
	 */
	private Integer packageType;

	/**
	 * 损耗照片
	 */
	private List<String> lossPic;

	/**
	 * 损耗配件
	 */
	private List<LossGoods> lossGoodsList;

}
