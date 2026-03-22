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
 * 系统广告(Advertisement)表实体类
 * @author caineng
 * @since 2022-06-08 17:07:18
 */
@Data
@TableName("t_advertisement")
public class Advertisement implements Serializable {

	private static final long serialVersionUID = -15L;

	// 0:不可用，1：可用，2：删除
	public static final int STATUS_OK = 1;

	public static final int STATUS_DEL = 2;

	public static final int CONTAIN_LINK_IS = 1;

	public static final int CONTAIN_LINK_NO = 0;

	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	//标题
	@TableField(value = "title")
	private String title;

	//含链接
	@TableField(value = "contain_link")
	private Integer containLink;

	//来源
	@TableField(value = "source")
	private String source;

	//具体内容
	@TableField(value = "content")
	private String content;

	/**
	 * 关联内容id
	 */
	@TableField(value = "link_content_id")
	private Integer linkContentId;

	//部署终端 1、车行端 2、骑手端 3、渠道端 4、修理店端
	@TableField(value = "deploy_terminal")
	private Integer deployTerminal;

	//位置
	@TableField(value = "position")
	private Integer position;

	@TableField(value = "banner")
	private String banner;

	//0下架  1正常  2 删除
	@TableField(value = "status")
	private Integer status;

	@TableField(value = "create_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	@TableField(value = "update_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date updateTime;

	@TableField(value = "create_user")
	private Long createUser;

	@TableField(value = "update_user")
	private Long updateUser;

}

