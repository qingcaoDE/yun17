package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 修理店(RepairShop)表实体类
 *
 * @author caineng
 * @since 2022-06-15 17:49:37
 */
@Data
@TableName("t_repair_shop")
public class RepairShop implements Serializable {

    private static final long serialVersionUID = -1123L;

    // 0：待审核，1：审核通过，2：冻结，3：审核不通过
    public static final int STATUS_DEFAULT = 0;
    public static final int STATUS_PASS = 1;
    public static final int STATUS_FROZEN = 2;
    public static final int STATUS_REJECT = 3;

    //主键id
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //车行id（t_merchants）
    @TableField(value = "merchants_id")
    private Long merchantsId;

    //修理店名称
    @TableField(value = "name")
    private String name;

    //关联账号 system_user id
    @TableField(value = "user_id")
    private Long userId;

    //省份/地区
    @TableField(value = "province")
    private String province;

    //市
    @TableField(value = "city")
    private String city;

    //区
    @TableField(value = "district")
    private String district;

    //地址
    @TableField(value = "address")
    private String address;

    //经度
    @TableField(value = "longitude")
    private Double longitude;

    //纬度
    @TableField(value = "latitude")
    private Double latitude;

    //联系人
    @TableField(value = "contact")
    private String contact;

    //联系电话
    @TableField(value = "phone")
    private String phone;

    //状态  0：待审核，1：审核通过，2：冻结，3：审核不通过
    @TableField(value = "status")
    private Integer status;

    //创建时间
    @TableField(value = "create_time")
    private Date createTime;

    //操作人
    @TableField(value = "operator_user")
    private Long operatorUser;

    //修改时间
    @TableField(value = "update_time")
    private Date updateTime;

    //详情
    @TableField(value = "detail")
    private String detail;

    @TableField(exist = false)
    private String loginName;

    //状态  0:不可用，1：可用，2：删除
    @TableField(exist = false)
    private Integer accountStatus;

    @TableField(exist = false)
    private String password;

    //营业执照
    @TableField(value = "business_license_pic")
    private String businessLicensePic;

    //门店图片
    @TableField(value = "signboard_pic")
    private String signboardPic;

    @TableField(value = "referral_code")
    private String referralCode;

    @TableField(value = "wx_balance")
    private Long wxBalance;


    @TableField(value = "ali_balance")
    private Long aliBalance;



}

