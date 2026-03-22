package com.hw.supere.mapper.common;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hw.common.core.entity.common.RoleMenu;
import com.hw.common.core.utils.datahandle.PageData;

import java.util.List;

/**
 * @ProjectName RoleMenuMapper
 * @author bicycle
 * @version 1.0.0
 * @Description 
 * @createTime 2021/4/3 0003 21:24
 */
@InterceptorIgnore(tenantLine = "1")
public interface RoleMenuMapper extends BaseMapper<RoleMenu> {

    //查询角色菜单列表
    List<Long> findRoleMenuList(Long roleId);

    //删除角色菜单
    void delRoleMenu(PageData pd);

}