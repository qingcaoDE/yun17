package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description (车辆各状态数据统计)
 * @PackageName com.hw.entity.statistics;
 * @Classname StatisticsCar
 * @Author hewen
 * @Date 2022-11-22 11:29 
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_statistics_car")
public class StatisticsCar extends StatisticsBaseEntity implements Serializable {

    private static final long serialVersionUID = 2631046715791528469L;

    public StatisticsCar() {
        setDefault();
    }

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 出租车辆
     */
    @TableField("renting")
    private Integer renting;

    /**
     * 以租代购(正在分期中的车辆)
     */
    @TableField("stages")
    private Integer stages;

    /**
     * 已出售（需要包含全款和以租代购所有期数已还完，状态变为已出售的车辆）
     */
    @TableField("sell")
    private Integer sell;

    /**
     * 可用车辆(闲置车辆)
     */
    @TableField("available")
    private Integer available;

    /**
     * 报废车辆
     */
    @TableField("scrap")
    private Integer scrap;

    /**
     * 扣押车辆
     */
    @TableField("seizure")
    private Integer seizure;

    /**
     * 丢失车辆
     */
    @TableField("lose")
    private Integer lose;

    /**
     * 调拨车辆
     */
    @TableField("allocation")
    private Integer allocation;

    /**
     * 逾期超过15天
     */
    @TableField("overdue_fifteen")
    private Integer overdueFifteen;

    /**
     * 逾期8-15天
     */
    @TableField("overdue_eight")
    private Integer overdueEight;

    /**
     * 逾期3至7天
     */
    @TableField("overdue_steven")
    private Integer overdueSteven;

    public void setDefault(){
        this.setId(0L);
        this.setMerchantsId(0L);
        this.setRenting(0);
        this.setStages(0);
        this.setSell(0);
        this.setAvailable(0);
        this.setScrap(0);
        this.setSeizure(0);
        this.setLose(0);
        this.setAllocation(0);
        this.setOverdueFifteen(0);
        this.setOverdueEight(0);
        this.setOverdueSteven(0);
        this.setCreateTime(new Date());
        this.setUpdateTime(new Date());
    }

}
