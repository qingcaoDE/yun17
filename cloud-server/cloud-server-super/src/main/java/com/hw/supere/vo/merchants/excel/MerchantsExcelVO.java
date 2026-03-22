package com.hw.supere.vo.merchants.excel;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Time;
import java.util.Date;

/**
 * @Description (商户文档vo)
 * @PackageName com.hw.vo.merchants
 * @Classname MerchantsExcelVO
 * @Author hewen
 * @Date 2023/1/3 9:56
 */
@Data
@ExcelIgnoreUnannotated
public class MerchantsExcelVO implements Serializable {

    private static final long serialVersionUID = 5047252149095463928L;

    /**
     * 车行名称
     */
    @ExcelProperty(value = "商户名称", index = 0)
    private String name;

    /**
     * 账号类型 1、直营账号  2代理商 3、普通商户 10 车辆厂家 11、中控厂家
     */
    @ExcelProperty(value = "商户类型", index = 1)
    private String merchantsType;

    /**
     * 商户性质  1企业  2个体工商户
     */
    @ExcelProperty(value = "商户性质", index = 2)
    private String merchantsNature;

    //账号
    @ExcelProperty(value = "登录账号", index = 3)
    private String account;

    /**
     * 税号
     */
    @ExcelProperty(value = "统一社会信用代码", index = 4)
    private String taxationNo;

    //营业执照
    @ExcelProperty(value = "营业执照", index = 5)
    private URL businessLicense;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "手机号码", index = 6)
    private String phone;

    @ExcelProperty(value = "身份证", index = 7)
    private String responsibleIdcard;

    @ExcelProperty(value = "负责人", index = 8)
    private String responsibleName;

    private String province;

    @ExcelProperty(value = "所在城市", index = 9)
    private String city;

    private String district;

    /**
     * 车行地址
     */
    @ExcelProperty(value = "车行地址", index = 10)
    private String address;

    @ExcelProperty(value = "账户余额（元）", index = 11)
    private BigDecimal balance;

    /**
     * 微信余额
     */
    @ExcelProperty(value = "微信余额（元）", index = 12)
    private BigDecimal wxBalance;

    /**
     * 支付宝余额
     */
    @ExcelProperty(value = "支付宝余额（元）", index = 13)
    private BigDecimal aliBalance;

    /**
     * 状态  0:不可用，1：可用，2：删除
     */
    @ExcelProperty(value = "状态", index = 14)
    private String statusName;

    /**
     * 提现状态 0、已冻结 1、正常
     */
    @ExcelProperty("提现状态")
    private String withdrawMoneyStatusName;

    /**
     * 创建时间
     */
    @ColumnWidth(17)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ExcelProperty("创建时间")
    private Date createTime;

    /**
     * 联系人
     */
    private String contact;

    //姓名
    private String accountUserName;

    //密码
    private String pass;

    //账号类型 1、直营账号  2代理商 3、普通商户 10 车辆厂家 11、中控厂家
    private Integer accountType;

    private Double ableWithdrawal;


    private Long neMerchantsPk;


    /**
     * 账号状态
     */
    private Integer accountStatus;

    /**
     * 是否需要同步数据到交管 是否违章对接 1、是 0、否
     */
    private Integer syncOrder;

    /**
     * 处理违章费用率
     */
    private BigDecimal violationRate;

    /**
     * 违章对接地址
     */
    private String violationUrl;


    /**
     * 备注
     */
    private String remark;

    /**
     * 操作人
     */
    private Long operatorUser;

    /**
     * 修改时间
     */
    private Date updateTime;

    private String longitude;

    private String latitude;

    private Time businessHoursStart;

    private Time businessHoursEnd;

    //合作协议
    private String cooperationAgreement;

    //区块链注册
    private Integer blockchainRegister;


    /**
     * 阿里区块链注册机构ID
     */
    private String organizationId;


}
