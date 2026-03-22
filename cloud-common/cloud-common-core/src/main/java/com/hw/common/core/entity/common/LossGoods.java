package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
@TableName("t_order_loss_goods")
public class LossGoods {

    public static final int FREE_STATUS_NO = 0;
    public static final int FREE_STATUS_YES = 1;

    /**
     * 是否维修 0 否 1是
     */
    public static final int STATUS_NO = 0;
    public static final int STATUS_YES = 1;

    /**
     * 2换车  1还车
     */
    public static final Integer BUY_TYPE_LOSS_RETURN = 1;
    public static final Integer BUY_TYPE_LOSS_CHANGE = 2;

    @JsonSerialize(using = ToStringSerializer.class)
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户支付id
     */
    @TableField(value = "user_pay_id")
    private Long userPayId;

    /**
     * 订单id
     */
    @TableField(value = "order_id")
    private Long orderId;

    /**
     * 损耗记录id
     */
    @TableField(value = "loss_id")
    private Long lossId;

    /**
     * 商城类型id
     */
    @TableField(value = "type_id")
    private Long typeId;

    /**
     * 商城类型名称
     */
    @TableField(value = "type_name")
    private String typeName;

    /**
     * 商城配件id
     */
    @TableField(value = "parts_id")
    private Long partsId;

    /**
     * 配件名称
     */
    @TableField("parts_name")
    private String partsName;

    /**
     * 商品信息
     */
    @TableField(value = "goods_info")
    private String goodsInfo;

    /**
     * 型号尺寸id
     */
    @TableField(value = "mode_id")
    private Long modeId;

    /**
     * 型号尺寸名称
     */
    @TableField(value = "mode_name")
    private String modeName;

    /**
     * 图片
     */
    @TableField(value = "pic")
    private String pic;

    /**
     * 单位
     */
    @TableField(value = "unit")
    private String unit;

    /**
     * 单价
     */
    @TableField(value = "price")
    private Long price;

    /**
     * 数量
     */
    @TableField(value = "num")
    private Integer num;

    /**
     * 总价
     */
    @TableField(value = "total_amount")
    private Long totalAmount;

    /**
     * 免单 0 否 1是
     */
    @TableField(value = "free_status")
    private Integer freeStatus;

    /**
     * 类型  1 还车类型 2 换车类型
     */
    @TableField(value = "type")
    private Integer type;

    /**
     * 还车id
     */
    @TableField(value = "return_pk")
    private Long returnPk;

    /**
     * 换车id
     */
    @TableField(value = "change_pk")
    private Long changePk;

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
    private Date updateTime;

    /**
     * 维修时间
     */
    @TableField(value = "maintenance_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date maintenanceTime;

    /**
     * 是否维修 0 否 1是
     */
    @TableField("status")
    private Integer status;

    /**
     * 库存id
     */
    @TableField("stock_id")
    private Long stockId;

    /**
     * 维修人id
     */
    @TableField("maintenance_user_id")
    private Long maintenanceUserId;

}
