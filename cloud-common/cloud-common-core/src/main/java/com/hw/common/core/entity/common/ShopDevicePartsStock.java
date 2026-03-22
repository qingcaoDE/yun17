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
 * @PackageName com.hw.core.entity.shop;
 * @Classname ShopDevicePartsStock 
 * @Author dxy
 * @Date 2023-12-26 03:38 
 */
@Data
@TableName("t_shop_device_parts_stock")
public class ShopDevicePartsStock implements Serializable {

	private static final long serialVersionUID = 1756983544591760523L;

	/**
	 * 状态1正常， 2删除
	 */
	public static final Integer STATUS_OK = 1;
	public static final Integer STATUS_DEL = 2;

	public static final int ONOFFLINE_ON = 1;
	public static final int ONOFFLINE_OFF = 2;

	/**
	 * id
	 */
   	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 商户id
	 */
   	@TableField("merchants_id")
	private Long merchantsId;

	/**
	 * 配件id
	 */
   	@TableField("parts_id")
	private Long partsId;

	/**
	 * 配件型号id
	 */
   	@TableField("parts_model_id")
	private Long partsModelId;

	/**
	 * 站点id
	 */
   	@TableField("vehicle_site_id")
	private Long vehicleSiteId;

	/**
	 * 库存数量
	 */
   	@TableField("stock")
	private Long stock;

	/**
	 * 1配件， 2骑手装备
	 */
	@TableField("type")
	private Integer type;

	/**
	 * 状态1正常， 2删除
	 */
	@TableField("status")
	private Integer status;

	/**
	 * 状态1上线， 2下线
	 */
	@TableField("on_off_line")
	private Integer onOffLine;

	/**
	 * 成本价
	 */
   	@TableField("cost_price")
	private Long costPrice;

	/**
	 * 责任人
	 */
   	@TableField("person_liable")
	private Long personLiable;

	/**
	 * 创建时间
	 */
   	@TableField("create_time")
	private Date createTime;

	/**
	 * 更新时间
	 */
   	@TableField("update_time")
	private Date updateTime;

	/**
	 * 操作人员
	 */
   	@TableField("operator_id")
	private Long operatorId;

}
