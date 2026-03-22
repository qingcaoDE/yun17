package com.hw.supere.service.common.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.RoleMenu;
import com.hw.common.core.utils.datahandle.PageData;
import com.hw.supere.mapper.common.RoleMenuMapper;
import com.hw.supere.service.common.IRoleMenuService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @ProjectName RoleMenuServiceImpl
 * @author bicycle
 * @version 1.0.0
 * @Description 
 * @createTime 2021/4/3 0003 21:35
 */
@Service
@Transactional(propagation = Propagation.SUPPORTS, readOnly = true, rollbackFor = Exception.class)
public class RoleMenuServiceImpl extends ServiceImpl<RoleMenuMapper, RoleMenu> implements IRoleMenuService {

    /**
     * @description 查询角色菜单
     */
    public List<Long> findRoleMenuList(Long roleId){
        return this.baseMapper.findRoleMenuList(roleId);
    }

    /**
     * @description 删除角色菜单
     */
    public void delRoleMenu(PageData pd){
        this.baseMapper.delRoleMenu(pd);
    }

}