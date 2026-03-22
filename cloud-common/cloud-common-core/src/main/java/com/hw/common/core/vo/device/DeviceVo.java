package com.hw.common.core.vo.device;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hw.common.core.entity.common.Device;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 车辆生类
 *
 * @author dingshijun
 * @date 2022-06-07
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceVo extends Device {

    private static final long serialVersionUID = -2930550905145439386L;

    private String vehicleModelName;//车型名称

    private String vehicleModelBrand;//车型品牌

    private String vehicleModelModel;//车型型号

    private String userGroupName;//适用群体名称

    private String siteName;//存放站点名称

    private String contact;//责任人

    private int idleDays;  //闲置天数

    private int possessDays;//持有天数

    private String merchantsName;//商户名称

    private boolean online;//是否在线

    private Long filePk; //文件id

    /**
     * 物联网卡号
     */
    private String simNo;

    /**
     * 物联网卡激活时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date simActiveTime;

    /**
     * 车型图片
     */
    private String vehicleModeImg;

    /**
     * 是否当前商户,1 是，0 不是
     */
    private Integer isCurrentMerchants;

}
