package com.hw.supere.vo.system;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * @Description (系统用户简易VO)
 * @PackageName com.hw.supere.vo.system
 * @Classname SystemUserEsayVO
 * @Author hewen
 * @Date 2023/4/14 14:56
 */
@Data
public class SystemUserEasyVO implements Serializable {

    private static final long serialVersionUID = -5861984676103476911L;

    /**
     * 用户 ID
     */
    private Long id;

    private Long merchantsId;

    /**
     * 类型 0：普通员工，1：管理员 区分是主账号还是子账号
     */
    @TableField(value = "type")
    private Integer type;

    /**
     * 姓名
     */
    @TableField("name")
    private String name;


}
