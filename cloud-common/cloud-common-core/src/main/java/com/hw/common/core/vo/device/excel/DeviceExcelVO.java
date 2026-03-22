package com.hw.common.core.vo.device.excel;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description (车辆导出vo)
 * @PackageName com.hw.supere.vo.device.excel
 * @Classname DeviceExcelVO
 * @Author hewen
 * @Date 2023/3/21 10:47
 */
@Data
@ExcelIgnoreUnannotated
public class DeviceExcelVO implements Serializable {

    private static final long serialVersionUID = 1155772288755876516L;

    //车辆编号
    @ExcelProperty(value = "车辆编号")
    private String deviceSn;

    /**
     * 车架号
     */
    @ExcelProperty(value = "车架号")
    private String frameSn;

    @ExcelProperty(value = "imei")
    private String imei;

    /**
     * 车牌号
     */
    @ExcelProperty(value = "车牌号")
    private String plateSn;

    @ExcelProperty(value = "商户名称")
    private String merchantsName;//商户名称

    @ExcelProperty(value = "所在地")
    private String siteName;//存放站点名称 所在地

    @ExcelProperty(value = "车型名称")
    private String vehicleModelName;//车型名称

    @ExcelProperty(value = "车型品牌")
    private String vehicleModelBrand;//车型品牌

    @ExcelProperty(value = "车型型号")
    private String vehicleModelModel;//车型型号

    @ExcelProperty(value = "闲置天数")
    private int idleDays;  //闲置天数

    @ExcelProperty(value = "持有天数")
    private int possessDays;//持有天数

    @ExcelProperty(value = "责任人")
    private String contact;//责任人

    /**
     * 保险单号
     */
    @ExcelProperty(value = "保险单号")
    private String insuranceNo;

    /**
     * 车辆总里程
     */
    @ExcelProperty(value = "车辆总里程")
    private BigDecimal totalMileage;

    /**
     * gps定位时间
     */
    @ColumnWidth(17)
    @ExcelProperty(value = "定位时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date gpsUpdateTime;

    /**
     * 物联网卡号
     */
    @ExcelProperty(value = "物联网卡号")
    private String simNo;

    /**
     * 物联网卡激活时间
     */
    @ExcelProperty(value = "物联网卡激活时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Data simActiveTime;

    /**
     * 开关锁状态 1开 2关
     */
    @ExcelProperty(value = "锁状态")
    private String eqStatusName;

    private Integer eqStatus;

    /**
     * 速度限制状态 0、不限 1、限速
     */
    @ExcelProperty(value = "限速状态")
    private String speedLimitStatusName;

    private Integer speedLimitStatus;

    @ExcelProperty(value = "是否在线")
    private String online;//是否在线

    /**
     * 状态：1：可用，2：删除，3：报废，4：丢失，5：扣押 6、冻结 7、出售 8、出租 9、以租代购中
     */
    @ExcelProperty(value = "车辆状态")
    private String status;

    /**
     * 创建时间
     */
    @ColumnWidth(17)
    @ExcelProperty(value = "创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date createTime;

}
