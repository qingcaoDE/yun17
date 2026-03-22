package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hw.common.core.exception.RollbackException;
import com.hw.common.core.vo.common.UserAreaTypesVO;
import lombok.Data;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 * @version 1.0.0
 * @ProjectName SystemUser
 * @Description 系统用户信息
 */
@Data
@TableName("system_user")
public class SystemUser implements Serializable {

    private static final long serialVersionUID = -4352868070794165001L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_INVALID = 0;

    public static final int STATUS_OK = 1;

    public static final int STATUS_DEL = 2;

    /**
     * 1 直营账号
     */
    public static final int DIRECT_ACCOUNT = 1;

    /**
     * 2 非直营
     */
    public static final int UN_DIRECT_ACCOUNT = 2;

    /**
     * 10 车辆厂家
     */
    public static final int VEHICLE_MANUFACTURER = 10;

    /**
     * 11 中控厂家
     */
    public static final int CENTRAL_CONTROL_MANUFACTURER = 11;

    //针对商户区分主账号(管理员) 与  子帐号
    public static final int MAIN_ACCOUNT = 1;

    public static final int CHILD_ACCOUNT = 0;

    /**
     * 是否初始密码，0表示是，1表示否
     */
    public static final int INIT_PASSWORD_YES = 0;

    public static final int INIT_PASSWORD_NO = 1;

    /**
     * 平台类型-商户
     */
    public static final int PLATFORM_TYPE_BUSINESS = 0;

    /**
     * 平台类型-平台
     */
    public static final int PLATFORM_TYPE_PLATFORM = 1;

    /**
     * 平台类型-厂家
     */
    public static final int PLATFORM_TYPE_MANUFACTURER = 2;

    /**
     * 用户 ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 车行id（t_merchants），超管后台、运营人员等其他管理端 0
     */
    @TableField(value = "merchants_id")
    private Long merchantsId;

    /**
     *  账号类型 1、直营账号  2代理商 3、普通商户 10 车辆厂家 11、中控厂家
     */
    @TableField(value = "merchants_account_type")
    private Integer merchantsAccountType;

    /**
     * 类型 0：普通员工，1：管理员 区分是主账号还是子账号
     */
    @TableField(value = "type")
    private Integer type;

    /**
     * 用户名
     */
    @TableField("login_name")
    @Size(min = 4, max = 60, message = "{range}")
    private String loginName;

    /**
     * 密码
     */
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @TableField("login_password")
    private String loginPassword;

    /**
     * 姓名
     */
    @TableField("name")
    private String name;

    /**
     * 性别  0：未知，1：男2：女
     */
    @TableField("sex")
    private Integer sex;

    /**
     * 邮箱
     */
    @TableField("EMAIL")
    @Size(max = 50, message = "{noMoreThan}")
    @Email(message = "{email}")
    private String email;

    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 出生日期
     */
    @TableField("birth_date")
    private String birthDate;

    /**
     * 地址
     */
    @TableField("address")
    private String address;

    /**
     * 头像地址
     */
    @TableField("head_address")
    private String headAddress;

    /**
     * 状态  0:不可用 冻结，1：可用，2：删除
     */
    @TableField("status")
    private Integer status;

    /**
     * 微信id
     */
    @TableField("open_id")
    private String openId;


    /**
     * 支付宝ID
     */
    @TableField("ali_user_id")
    private String aliUserId;

    /**
     * 是否初始密码
     */
    @TableField("init_password")
    private Integer initPassword;

    /**
     * 密码输入错误次数
     */
    @TableField("pwd_error_num")
    private Integer pwdErrorNum;

    /**
     * 密码输入错误时间
     */
    @TableField("pwd_error_time")
    private Date pwdErrorTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 平台类型 0、商户端 1、平台 2、厂家端
     */
    @TableField("platform_type")
    private Integer platformType;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 创建人
     */
    @TableField("create_user")
    private Long createUser;

    /**
     * 修改人
     */
    @TableField("update_user")
    private Long updateUser;

    /**
     * 姓名
     */
    @TableField("id_name")
    private String idName;

    /**
     * 证
     */
    @TableField("id_card")
    private String idCard;

    /**
     * 支付密码
     */
    @TableField("pay_pwd")
    private String payPwd;

    @TableField("pay_pwd_salt")
    private String payPwdSalt;

    /**
     * 省
     */
    @TableField("province")
    private String province;

    /**
     * 市
     */
    @TableField("city")
    private String city;

    /**
     * 区
     */
    @TableField("area")
    private String area;

    /**
     * 负责人
     */
    @TableField("responsibility")
    private String responsibility;

    /**
     * 通信类型 中控厂家使用字段 1：九来、2：康凯斯、3：万位、4：泰比特、5：影卫、6：德威
     */
    @TableField("communication_type")
    private Integer communicationType;

    /**
     * 修改时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 最后登录时间
     */
    @TableField("last_login_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastLoginTime;

    /**
     * 区域类型  0、非区域账号 1、区域账号
     */
    @TableField("area_type")
    private Integer areaType;

    /**
     * 数据权限 0、查询所有 1、仅查看自己 子账号使用
     */
    @TableField("data_permissions")
    private Integer dataPermissions;

    /**
     * 0、正常 1、冻结 冻结关联 在主账号冻结时 相关子子账号同步冻结，解冻操作时 上一次的冻结操作下的子账号与主账号同步解冻
     */
    @TableField("freeze_association")
    private Integer freezeAssociation;

    @TableField(exist = false)
    private Long authUser;

    //辅助添加
    @TableField(exist = false)
    private String oldLoginName;

    @TableField(exist = false)
    private String fileIds;

    @TableField(exist = false)
    private String ids;

    @TableField(exist = false)
    private Long roleId;//角色

    @TableField(exist = false)
    private Long siteId;//站点

    @TableField(exist = false)
    private String roleName;//角色

    @TableField(exist = false)
    private String siteName;//站点

    @TableField(exist = false)
    private Boolean repairUserFlag;

    /**
     * 管理区域
     */
    @TableField(exist = false)
    private List<UserAreaTypesVO> regions;

    /**
     * 用户商户类型集合
     */
    private transient List<Integer> merchantTypes;

    /**
     * 管理商户合集
     */
    private transient List<Long> merchants;

    /**
     * 商户端检测账号
     * 说明：原先命令存在问题，序列化时会扫描get方法当成属性值进行处理，导致超管没有商户id而出现非法访问的提示
     *
     * @return
     */
    public long checkAndGetSystemMerchantsId() throws RollbackException {
        if (this.platformType != SystemUser.PLATFORM_TYPE_PLATFORM) {
            if (this.merchantsId == null || this.merchantsId <= 0) {
                throw new RollbackException("非商户端账号，不允许访问商户端！");
            }
        }
        if (this.platformType == SystemUser.PLATFORM_TYPE_PLATFORM) {
            return 0;
        }
        return this.merchantsId;
    }

}
