package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.Date;


@Data
@TableName("t_user")
public class ClientUser {

    public static final int LOGIN_TYPE_ALIPAY = 1;

    public static final int LOGIN_TYPE_WX = 2;

    public static final int VERIFICATION_STATUS_NO = 0;

    public static final int VERIFICATION_STATUS_SUCCESS = 1;

    public static final int STATUS_OK = 0;  //正常

    public static final int STATUS_LOGOUT = 1;  //注销

    public static final int STATUS_DEL = 2; //删除

    public static final int STATUS_BLACK = -1; //黑名单

    /**
     * 0 男 1 女
     */
    public static final int SEX_MALE = 0;

    public static final int SEX_FEMALE = 1;

    public static final int PROMOTION_STATUS_NO = 0;
    public static final int PROMOTION_STATUS_YES = 1;

    //提现状态 0、已冻结
    public static final Integer WITHDRAW_MONEY_FREEZE = 0;

    //提现状态 1、正常
    public static final Integer WITHDRAW_MONEY_NORMAL = 1;

    @TableId(value = "user_pk", type = IdType.AUTO)
    private Long userPk;

    /**
     * 手机号
     */
    @TableField(value = "user_phone")
    private String userPhone;

    /**
     * 用户名
     */
    @TableField(value = "user_name")
    private String userName;

    /**
     * 性别 0、男 1、女
     */
    @TableField(value = "sex")
    private Integer sex;

    /**
     * 年龄
     */
    @TableField(value = "age")
    private Integer age;

    /**
     * 地址
     */
    @TableField(value = "address")
    private String address;

    /**
     * 真实名称
     */
    @TableField(value = "id_name")
    private String idName;

    /**
     * 国籍
     */
    @TableField(value = "nationality")
    private String nationality;

    /**
     * 身份证
     */
    @TableField(value = "id_card")
    private String idCard;

    /**
     * 微信联合id
     */
    @TableField(value = "wx_union_id")
    private String wxUnionId;

    /**
     * 支付宝用户id
     */
    @TableField(value = "ali_user_id")
    private String aliUserId;

    /**
     * 微信开放id
     */
    @TableField(value = "wx_open_id")
    private String wxOpenId;

    /**
     * 状态 0、正常 1、注销 2、删除 -1、黑名单
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 提现状态 0、已冻结 1、正常
     */
    @TableField("withdraw_money_status")
    private Integer withdrawMoneyStatus;

    /**
     * 1、支付宝 2、微信
     */
    @TableField(value = "source")
    private Integer source;

    /**
     * 实名认证 0、默认 1、成功
     */
    @TableField(value = "verification_status")
    private Integer verificationStatus;

    /**
     * 省份
     */
    @TableField(value = "province")
    private String province;

    /**
     * 城市
     */
    @TableField(value = "city")
    private String city;

    /**
     * 头像地址
     */
    @TableField(value = "head_img")
    private String headImg;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 修改时间
     */
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 二维码
     */
    @TableField(value = "qr_code")
    private String qrCode;

    /**
     * 支付密码
     */
    @TableField(value = "pay_pwd")
    private String payPwd;

    /**
     * 支付盐值
     */
    @JsonIgnore
    @TableField(value = "pwd_salt")
    private String pwdSalt;

    /**
     * 风险 reject[拒绝],validate[待定],accept[通过]
     */
    @TableField(value = "risk_decision")
    private String riskDecision;

    /**
     * 风险分数
     */
    @TableField(value = "risk_score")
    private String riskScore;

    /**
     * 推荐用户id
     */
    @TableField(value = "referral_user_id")
    private Long referralUserId;

    /**
     * 推荐时间
     */
    @TableField(value = "referral_time")
    private Date referralTime;

    /**
     * 身份证正面地址
     */
    @TableField(value = "card_face_file_pk")
    private Long cardFaceFilePk;

    /**
     * 身份证背面地址
     */
    @TableField(value = "card_back_file_pk")
    private Long cardBackFilePk;


    /**
     * 推广用户 0 否 1 是
     */
    @TableField(value = "promotion_status")
    private Integer promotionStatus;


    //注销原因
    @TableField(value = "logoff_reason")
    private String logoffReason;

    //注销图片
    @TableField(value = "logoff_pic")
    private String logoffPic;

}
