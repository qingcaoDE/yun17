package com.hw.supere.mapper.common;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.utils.datahandle.PageData;
import com.hw.supere.vo.system.SystemUserEasyVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName UserMapper
 * @Description 
 * @createTime 2021/4/3 0003 21:24
 */
public interface UserMapper extends BaseMapper<SystemUser> {

    //查询数据分页列表
    IPage<SystemUser> findListPage(Page page, @Param("obj") QueryRequest request);

    /**
     * @Description (根据商户id集合获取对应用户列表)
     * @Date 2023/4/14 14:50
     * @param merchantsIds
     * @param page
     * @Return com.baomidou.mybatisplus.core.metadata.IPage<com.hw.core.entity.system.SystemUser>
     * @Throws
     * @Author hewen
     */
    IPage<SystemUserEasyVO> getListByMerchantsIds(@Param("merchantsIds") List<Long> merchantsIds, Page<SystemUser> page);

    //查询数据列表
    List<SystemUser> findList(SystemUser user);


    /**
     * @Description (获取单个用户)
     * @Date 2022/12/2 10:05
     * @param id
     * @Return com.hw.entity.system.SystemUser
     * @Throws
     * @Author hewen
     */
    SystemUser get(@Param("id") Integer id);

    //查询用户详情
    PageData findUserInfo(PageData pd);

    //询用户角色信息
    List<Role> findUserRoleList(PageData pd);
    //删除用户角色

    void delUserRole(PageData pd);

    List<Long> findMerchantsByCondition(@Param("obj") QueryRequest request);

    /**
     * @Description (查询厂家信息列表)
     * @Date 2022/12/19 15:02
     * @param merchantsAccountType
     * @param platformType
     * @param statusDel
     * @param name
     * @param loginName
     * @param phone
     * @param status
     * @param page
     * @Return com.baomidou.mybatisplus.core.metadata.IPage<com.hw.entity.system.SystemUser>
     * @Throws
     * @Author hewen
     */
    IPage<SystemUser> getManufactorList(Page<SystemUser> page,
                                        @Param("merchantsAccountType") Integer merchantsAccountType,
                                        @Param("platformType") Integer platformType,
                                        @Param("statusDel") Integer statusDel,
                                        @Param("name") String name,
                                        @Param("loginName") String loginName,
                                        @Param("phone") String phone,
                                        @Param("status") Integer status,
                                        @Param("merchants") List<Long> merchants);

}