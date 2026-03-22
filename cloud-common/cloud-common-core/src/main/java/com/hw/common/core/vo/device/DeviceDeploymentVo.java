package com.hw.common.core.vo.device;

import com.hw.common.core.entity.common.DeviceDeployment;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceDeploymentVo extends DeviceDeployment {

    private static final long serialVersionUID = -277709186912258797L;

    private String deviceSn;//车辆编号

    private String imei;//IMEI

    private String frameSn;//车架编号

    private String vehicleModelName;//车型名称

    private String vehicleModelBrand;//品牌

    private String vehicleModelModel;//车型型号

    private String merchantsName;

    private String siteName;//存放站点名称

    private Integer communicationType;//通讯类型 1：九来、2：康凯斯、3：万位、4：泰比特、5：影卫、6：德威

    private String newMerchantsName;

    private String oldMerchantsName;

    private String auditUserName;

    /**
     * 调度集合id
     */
    private List<Long> idList;

    /**
     * 审批状态
     */
    private Integer status;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 拥有者id
     */
    private Long holderId;

}
