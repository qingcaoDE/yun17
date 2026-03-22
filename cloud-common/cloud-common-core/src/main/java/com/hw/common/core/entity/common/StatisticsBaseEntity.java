package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description (统计基础类型)
 * @PackageName com.hw.entity.statistics
 * @Classname StatisticsBaseEntity
 * @Author hewen
 * @Date 2022/11/24 10:46
 */
@Data
public class StatisticsBaseEntity implements Serializable {

    /**
     * 车行id
     */
    @TableField("merchants_id")
    private Long merchantsId;

    /**
     * 截止日期
     */
    @TableField("yesterday")
    private String yesterday;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;

}
