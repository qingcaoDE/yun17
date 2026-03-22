package com.hw.common.core.vo.order;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hw.common.core.entity.common.UserOrder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserOrderVo extends UserOrder {
    // 不在线0，在线1
    public static final Integer ONLINE_STATUS_OFFLINE = 0;
    public static final Integer ONLINE_STATUS_ONLINE = 1;

    /**
     * 1免押，2不免押
     */
    public static final Integer FREE_DEPOSIT_STATUS = 1;
    public static final Integer UNFREE_DEPOSIT_STATUS = 2;

    //平台服务名称
    private String platformServiceName;

    private String idName;

    private String userPhone;

    /**
     * 车辆编号
     */
    private String deviceSn;

    /**
     * IMEI号
     */
    private String imei;

    /**
     * 车架号
     */
    private String frameSn;

    //套餐类型  1：长租，2：短租，3：分期购，4：全款购
    private Integer packageType;
    //计费模式
    private Integer priceModel;
    //周期
    private Integer period;
    //总结
    private Long price;
    //使用状态 0 未使用 1 使用中 2 锁定
    private Integer useStatus;
    //状态：1：可用，2：删除，3：报废，4：丢失，5：扣押，6：冻结
    private Integer deviceStatus;
    //已还期数
    private Integer alreadyPeriod;
    //订单最终状态
    private Integer orderFinalStatus;
    //分期状态  0正常  1逾期  2延期  3解绑
    private Integer instalmentStatus;
    //在线状态  0断线 1在线
    private Integer onlineStatus;
    //已租时长
    private Integer alreadyRentPeriod;
    //剩余天数
    private Integer surplusDays;
    //逾期时长
    private Integer delayDays;
    //套餐押金
    private Long packageDeposit;

    /**
     * 周期时间
     */
    private Integer periodDays;

    /**
     * 支付成功期数
     */
    private Long successPayCount;

    /**
     * 支付成功金额
     */
    private Long successPayRentAmount;

    //标识  1租 2买
    private Integer orderFlag;

    /**
     * 还车状态 0 默认用户还车 1 强制解绑
     */
    private Integer returnType;

    /**
     * 套餐名称
     */
    private String packageName;

    /**
     * 取车点名称
     */
    private String fetchSiteName;

    /**
     * 还车id
     */
    private Long returnPk;

    /**
     * 1免押，2不免押
     */
    private Integer freeDepositStatus;

    /**
     * 业务员姓名
     */
    private String salesmanName;

    /**
     * 推荐方
     */
    private String recommendName;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 部署渠道  1：支付宝，2：微信
     */
    private Integer channel;

    /**
     * 商户服务
     */
    private String merchantsInsurances;

    /**
     * 平台服务
     */
    private String systemInsurances;

    /**
     * 商户名称
     */
    private String merchantsName;

    /**
     * 合同地址 新代扣
     */
    private String contractUrl;

    /**
     * 业务员
     */
    private Long salesman;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GTM+8")
    private Date returnTime;

    /**
     * 责任人
     */
    private String holderName;

    /**
     * 站点id
     */
    private Long siteId;

    /**
     * 站点名称
     */
    private String siteName;

    /**
     * 站点服务人id
     */
    private Long siteUserId;

    /**
     * 站点服务人姓名
     */
    private String siteUserName;

    /**
     * 电池成本价
     */
    private Long costPrice;


}
