package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description (昨日车辆数据统计)
 * @PackageName com.hw.entity.statistics;
 * @Classname StatisticsYesCar
 * @Author hewen
 * @Date 2022-11-22 11:49 
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_statistics_yes_car")
public class StatisticsYesCar extends StatisticsBaseEntity implements Serializable {

    private static final long serialVersionUID = 1570723664186576948L;

    public StatisticsYesCar() {
        setDefault();
    }

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 昨日新增车辆
     */
    @TableField("newly")
    private Integer newly;

    /**
     * 昨日调拨车辆
     */
    @TableField("allocation")
    private Integer allocation;

    /**
     * 昨日调入车辆
     */
    @TableField("allocation_in")
    private Integer allocationIn;

    /**
     * 昨日退租车辆
     */
    @TableField("renting_out")
    private Integer rentingOut;

    /**
     * 昨日扣押车辆
     */
    @TableField("seizure")
    private Integer seizure;

    /**
     * 昨日丢失车辆
     */
    @TableField("lose")
    private Integer lose;

    /**
     * 昨日新租车辆
     */
    @TableField("renting")
    private Integer renting;

    /**
     * 昨日新增以租代购车辆(正在分期中的车辆)
     */
    @TableField("stages")
    private Integer stages;

    /**
     * 昨日新增出售车辆
     */
    @TableField("sell")
    private Integer sell;

    /**
     * 昨日新增逾期订单
     */
    @TableField("overdue")
    private Integer overdue;

    public void setDefault(){
        this.setId(0L);
        this.setYesterday("");
        this.setMerchantsId(0L);
        this.setNewly(0);
        this.setAllocation(0);
        this.setAllocationIn(0);
        this.setRentingOut(0);
        this.setSeizure(0);
        this.setLose(0);
        this.setRenting(0);
        this.setStages(0);
        this.setSell(0);
        this.setOverdue(0);
    }

}
