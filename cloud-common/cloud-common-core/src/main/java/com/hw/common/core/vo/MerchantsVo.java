package com.hw.common.core.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hw.common.core.entity.common.Merchants;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 商户衍生类
 * @author dingshijun
 * @date 2022-06-07
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class MerchantsVo extends Merchants {

    private static final long serialVersionUID = -5933785662295684212L;

    //账号
    private String account;

    //姓名
    private String accountUserName;

    //密码
    private String pass;

    //账号类型 1、直营账号  2、代理商 3、普通商户 10 车辆厂家 11、中控厂家
    private Integer accountType;

    //账号类型 1、直营账号  2、代理商 3、普通商户 10 车辆厂家 11、中控厂家
    private List<Integer> accountTypes;

    private Double ableWithdrawal;

    private Double balance;

    private Long neMerchantsPk;

    //角色id
    private Long roleId;

    private String roleName;

    //站点
    private Long siteId;

    private String siteName;

    private Long systemUserId;

    private String systemUserName;

    private String systemUserPhone;

    /**
     * 微信余额
     */
    private Long wxBalance;

    /**
     * 支付宝余额
     */
    private Long aliBalance;

    /**
     * 账号状态
     */
    private Integer accountStatus;

    /**
     * 系统用户表中 数据权限 0、查询所有 1、仅查看自己 子账号使用
     */
    private Integer dataPermissions;

    /**
     * 操作人名称
     */
    private String operatorUserName;

    @JsonIgnore
    private transient Integer pageSize;

    @JsonIgnore
    private transient Integer pageNum;

}
