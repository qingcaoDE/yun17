package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 商机库(BusinessOpportunity)表实体类
 *
 * @author caineng
 * @since 2022-05-08 16:42:57
 */
@Data
@TableName("t_business_opportunity")
public class BusinessOpportunity implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0：未合作，1：合作，2：删除
    public static final int STATUS_N = 0;
    public static final int STATUS_Y = 1;
    public static final int STATUS_DEL = 2;

    //类型，0：未知，1：配送公司，2：配送站点，3：人资公司
    public static final Integer TYPE_DEF = 0;
    public static final Integer TYPE_COMPANY = 1;
    public static final Integer TYPE_SITE = 2;
    public static final Integer TYPE_RESOURCES = 3;

    //主键id
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //车行id（t_merchants）
    @TableField(value = "merchants_id")
//    @JsonIgnore  (超管新建商机需要选择商户)
    private Long merchantsId;

    //骑手来源id（t_rider_source）
    @TableField(value = "source_id")
    @JsonIgnore
    private Long sourceId=0L;

    //骑手来源标签id（t_rider_source_lable）
    @TableField(value = "lable_id")
    private Long lableId=0L;

    //创建时间
    @TableField(value = "create_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    //操作人
    @TableField(value = "operator_user")
    @JsonIgnore
    private Long operatorUser;

    //修改时间
    @TableField(value = "update_time")
    @JsonIgnore
    private Date updateTime;

    //公司名称
    @TableField(value = "name")
    private String name;

    //站点
    @TableField(value = "site_name")
    private String siteName;

    //类型，0：未知，1：配送公司，2：配送站点，3：人资公司，4：修理店 5 售卖
    @TableField(value = "type")
    private Integer type;

    //品牌
    @TableField(value = "brand")
    private String brand;

    //骑手数量
    @TableField(value = "rider_num")
    private Integer riderNum;

    //联系人
    @TableField(value = "contact")
    private String contact;

    //联系电话
    @TableField(value = "phone")
    private String phone;

    //省份/地区
    @TableField(value = "province")
    private String province;

    //市
    @TableField(value = "city")
    private String city;

    //区
    @TableField(value = "district")
    private String district;

    //详细地址
    @TableField(value = "address")
    private String address;

    //经度
    @TableField(value = "longitude")
    private Double longitude;

    //纬度
    @TableField(value = "latitude")
    private Double latitude;

    //合同地址
    @TableField(value = "contract_url")
    private String contractUrl;

    //合作日期
    @TableField(value = "cooperation_date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date cooperationDate;

    //业务员
    @TableField(value = "salesman")
    private String salesman;

    //状态  0：未合作，1：合作，2：删除
    @TableField(value = "status")
    private Integer status;

    //    用户数量
    @TableField(exist = false)
    private int userNum;

    /**
     * 渠道用户id
     */
    @TableField(value = "channel_user_pk")
    private String channelUserPk;
}

