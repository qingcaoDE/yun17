package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_statistics_business")
public class Demo extends StatisticsBaseEntity implements Serializable {

    private static final long serialVersionUID = 1560117006452060440L;

    public Demo() {
        setDefault();
    }

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 昨日新增拜访商机数
     */
    @TableField("newly")
    private Integer newly;

    /**
     * 昨日新增未合作商机数
     */
    @TableField("un_cooperation")
    private Integer unCooperation;

    /**
     * 昨日新增已合作商机数
     */
    @TableField("cooperation")
    private Integer cooperation;

    /**
     * 总拜访商机总数
     */
    @TableField("newly_total")
    private Integer newlyTotal;

    /**
     * 未合作商机总数
     */
    @TableField("un_cooperation_total")
    private Integer unCooperationTotal;

    /**
     * 已合作商机总数
     */
    @TableField("cooperation_total")
    private Integer cooperationTotal;

    public void setDefault(){
        this.setId(0L);
        this.setMerchantsId(0L);
        this.setNewly(0);
        this.setUnCooperation(0);
        this.setCooperation(0);
        this.setNewlyTotal(0);
        this.setUnCooperationTotal(0);
        this.setCooperationTotal(0);
        this.setCreateTime(new Date());
        this.setUpdateTime(new Date());
    }

}
