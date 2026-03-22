package com.hw.supere.service.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.utils.datahandle.PageData;

import java.util.List;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName IRoleService
 * @Description 
 * @createTime 2021/4/3 0003 21:28
 */
public interface IRoleService extends IService<Role> {

    //查询数据分页列表
    IPage<Role> findListPage(Role role, QueryRequest request);

    //查询数据分页列表
    IPage<Role> findInitMerchantsRoleListPage(QueryRequest request);


    //查询数据列表
    List<Role> findSimpleList(PageData pd);

    //查询数据列表
    List<Role> findList(Role role);

    /**
     * 保存或更新 角色
     *
     * @param pd
     */
    void saveOrUpdate(long userId, PageData pd);

    /**
     * @Description (获取用户角色)
     * @Date 2023/1/13 16:53
     * @param userId
     * @Return com.hw.entity.system.Role
     * @Throws
     * @Author hewen
     */
    Role getUserRole(Long userId);

}