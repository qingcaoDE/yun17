package com.hw.common.core.constants.entity;

/**
 * @Description 公共常量池
 * @PackageName com.hw.core.constants.entity
 * @Classname PublicConstants
 * @Author hewen
 * @Date 2023/7/14 9:51
 */
public class PublicConstants {

	/**
	 * 删除 1、是
	 */
	public static final Integer DELETED_YES = 1;

	/**
	 * 删除 2、否
	 */
	public static final Integer DELETED_NO = 2;

	/**
	 * 超管平台
	 */
	public static final Integer PLATFORMTYPE_SUPER = 1;

	/**
	 * 商户平台
	 */
	public static final Integer PLATFORMTYPE_MERCHANTS = 0;

	/**
	 * 骑手平台
	 */
	public static final Integer PLATFORMTYPE_USER = 20;

	/**
	 * 使用类型字段名
	 */
	public static final String USE_TYPE = "useType";

	/**
	 * 使用类型 1、车辆
	 */
	public static final int USE_TYPE_DEVICE = 1;

	/**
	 * 使用类型 2、电池
	 */
	public static final int USE_TYPE_BATTERY = 2;

	/**
	 * 使用类型 3、电话卡
	 */
	public static final int USE_TYPE_PHONE_CARD = 3;

	/**
	 *  使用类型 4、商品
	 */
	public static final int USE_TYPE_GOODS = 4;

	/**
	 * 使用类型 5、配件
	 */
	public static final int USE_TYPE_ACCESSORY = 5;

	/**
	 *  冻结关联 0、正常
	 */
	public static final int FREEZE_ASSOCIATION_NORMAL = 0;

	/**
	 *  冻结关联 1、冻结
	 */
	public static final int FREEZE_ASSOCIATION_RELATION = 1;

	// 0:禁用，1：可用，2：删除
	public static final int STATUS_NO = 0;

	public static final int STATUS_OK = 1;

	public static final int STATUS_DEL = 2;

	//未免单
	public static final int FREE_STATUS_NO = 0;

	//已免单
	public static final int FREE_STATUS_YES = 1;

	/**
	 * 上下架，1上架
	 */
	public static final int ONLINE = 1;

	/**
	 * 上下架，2下架
	 */
	public static final int OFFLINE = 2;

	/**
	 * 1配件
	 */
	public static final int TYPE_PARTS = 1;

	/**
	 * 2骑手装备
	 */
	public static final int TYPE_USER_PARTS = 2;

}
