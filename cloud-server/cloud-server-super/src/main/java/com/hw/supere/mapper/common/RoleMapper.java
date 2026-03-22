package com.hw.supere.mapper.common;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.utils.datahandle.PageData;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @ProjectName RoleMapper
 * @author bicycle
 * @version 1.0.0
 * @Description 
 * @createTime 2021/4/3 0003 21:24
 */
public interface RoleMapper extends BaseMapper<Role> {

    //查询数据分页列表
    IPage<Role> findListPage(Page page, @Param("obj") Role role);

    //查询数据分页列表
    IPage<Role> findInitMerchantsRoleListPage(Page page, @Param("obj") QueryRequest queryRequest);



    //查询数据列表
    List<Role> findSimpleList(PageData pd);

    /**
     * @Description (获取用户角色)
     * @Date 2023/1/13 16:57
     * @param userId
     * @Return com.hw.entity.system.Role
     * @Throws
     * @Author hewen       
     */
    Role getUserRole(Long userId);

}