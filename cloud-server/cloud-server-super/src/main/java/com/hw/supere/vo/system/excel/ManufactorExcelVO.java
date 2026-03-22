package com.hw.supere.vo.system.excel;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description (中控厂家文档VO)
 * @PackageName com.hw.supere.vo.system.excel
 * @Classname ManufactorExcelVO
 * @Author hewen
 * @Date 2023/3/25 16:36
 */
@Data
@ExcelIgnoreUnannotated
public class ManufactorExcelVO implements Serializable {

    private static final long serialVersionUID = -197894972414389297L;

    /**
     * 厂家名称
     */
    @ExcelProperty(value = "厂家名称")
    private String name;

    /**
     * 通讯类型  1：九来、2：康凯斯、3：万位、4：泰比特、5：影卫、6：德威
     */
    @ExcelProperty(value = "通讯类型")
    private String communicationType;

    /**
     * 用户名
     */
    @ExcelProperty(value = "登录账号")
    private String loginName;

    /**
     * 负责人
     */
    @ExcelProperty(value = "负责人")
    private String responsibility;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "手机号")
    private String phone;

    /**
     * 市
     */
    @ExcelProperty(value = "所在城市")
    private String city;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    private String address;

    /**
     * 状态  0:禁用，1：正常，2：删除
     */
    @ExcelProperty(value = "状态")
    private String status;

    @ColumnWidth(17)
    @ExcelProperty(value = "创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date createTime;

}
