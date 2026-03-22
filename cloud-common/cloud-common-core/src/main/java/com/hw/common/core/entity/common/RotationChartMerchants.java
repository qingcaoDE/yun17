package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description 商户广告轮播图
 * @PackageName com.hw.core.entity.config;
 * @Classname RotationChartMerchants
 * @Author hewen
 * @Date 2023-11-10 05:19
 */
@Data
@TableName("t_rotation_chart_merchants")
public class RotationChartMerchants implements Serializable {

	private static final long serialVersionUID = 8337227701231056693L;

	//是否包含连接 1、是
	public static final Integer LINK_YES = 1;

	//是否包含连接 0、否
	public static final Integer LINK_NO = 0;

	//车型用途 1、配送车
	public static final Integer VEHICLE_TYPE_DELIVERY = 1;

	//车型用途 2、家用车
	public static final Integer VEHICLE_TYPE_HOUSEHOLD = 2;

	//租售性质 1、租车
	public static final Integer NATURE_RENT = 1;

	//租售性质 2、买车
	public static final Integer NATURE_BUY = 2;

	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 商户id
	 */
	@TableField("merchants_id")
	private Long merchantsId;

	/**
	 * 标题
	 */
	@TableField("title")
	private String title;

	/**
	 * 是否包含连接 1、是 0、否
	 */
	@TableField("link")
	private Integer link;

	/**
	 * 自定义链接
	 */
	@TableField("custom_link")
	private String customLink;

	/**
	 * 内容类型 1、车架 2、电池 3、电话卡 4、自定义链接
	 */
	@TableField("use_type")
	private Integer useType;

	/**
	 * 内容id
	 */
	@TableField("content_id")
	private Long contentId;

	/**
	 * 套餐id
	 */
	@TableField("package_id")
	private Long packageId;

	/**
	 * 车型用途 1、配送车 2、家用车
	 */
	@TableField("vehicle_type")
	private Integer vehicleType;

	/**
	 * 租售性质 1、租车 2、买车
	 */
	@TableField("nature")
	private Integer nature;

	/**
	 * 图片地址
	 */
	@TableField("img_url")
	private String imgUrl;

	/**
	 * 上下架 1、上架 2、下架
	 */
	@TableField("online")
	private Integer online;

	/**
	 * 创建时间
	 */
	@TableField("create_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	/**
	 * 创建人
	 */
	@TableField("create_user")
	private Long createUser;

	/**
	 * 修改时间
	 */
	@TableField("update_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date updateTime;

	/**
	 * 修改人
	 */
	@TableField("update_user")
	private Long updateUser;

	/**
	 * 删除 1、是 2、否
	 */
	@TableField("deleted")
	private Integer deleted;

}
