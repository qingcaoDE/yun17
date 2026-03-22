package com.hw.supere.service.common;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.RoleMenu;
import com.hw.common.core.utils.datahandle.PageData;

import java.util.List;

/**
 * @ProjectName IRoleMenuService
 * @author bicycle
 * @version 1.0.0
 * @Description 
 * @createTime 2021/4/3 0003 21:28
 */
public interface IRoleMenuService extends IService<RoleMenu> {

    //查询角色菜单权限
    List<Long> findRoleMenuList(Long roleId);

    //查询数据列表
    void delRoleMenu(PageData pd);

}