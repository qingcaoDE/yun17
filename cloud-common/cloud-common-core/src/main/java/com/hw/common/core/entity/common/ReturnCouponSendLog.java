package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import java.util.Date;

/**
 * @Description (还车后发送优惠券记录)
 * @PackageName com.hw.core.entity.coupon;
 * @Classname ReturnCouponSendLog 
 * @Author dxy
 * @Date 2023-04-14 02:15 
 */
@Data
@TableName("t_return_coupon_send_log")
public class ReturnCouponSendLog implements Serializable {

	private static final long serialVersionUID = 3829626786755791770L;

   	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 订单id
	 */
   	@TableField("order_pk")
	private Long orderPk;

	/**
	 * 商户id
	 */
   	@TableField("merchants_pk")
	private Long merchantsPk;

	/**
	 * 用户id
	 */
   	@TableField("user_pk")
	private Long userPk;

	/**
	 * 优惠券id集合
	 */
   	@TableField("coupon_pks")
	private String couponPks;

	/**
	 * 优惠券总金额
	 */
   	@TableField("total_money")
	private Long totalMoney;

	/**
	 * 创建时间
	 */
   	@TableField("create_time")
	private Date createTime;

	/**
	 * 修改时间
	 */
   	@TableField("update_time")
	private Date updateTime;

}
