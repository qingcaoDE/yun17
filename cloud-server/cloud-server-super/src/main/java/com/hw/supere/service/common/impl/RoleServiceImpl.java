package com.hw.supere.service.common.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.entity.common.RoleMenu;
import com.hw.common.core.utils.datahandle.PageData;
import com.hw.common.core.utils.verify.Verify;
import com.hw.supere.mapper.common.RoleMapper;
import com.hw.supere.service.common.IRoleMenuService;
import com.hw.supere.service.common.IRoleService;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName RoleServiceImpl
 * @Description 
 * @createTime 2021/4/3 0003 21:36
 */
@Service
@Transactional(propagation = Propagation.SUPPORTS, readOnly = true, rollbackFor = Exception.class)
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements IRoleService {

    @Autowired
    private IRoleMenuService roleMenuService;

    /**
     * @title findListPage
     * @description 查询数据分页列表
     * @author bicycle
     * @updateTime 2021/4/3 0003 21:36
     */
    public IPage<Role> findListPage(Role role, QueryRequest request) {
        Page<Role> page = new Page<>(request.getPageNum(), request.getPageSize());
        return this.baseMapper.findListPage(page, role);
    }

    @Override
    public IPage<Role> findInitMerchantsRoleListPage(QueryRequest request) {
        Page<Role> page = new Page<>(request.getPageNum(), request.getPageSize());
        return this.baseMapper.findInitMerchantsRoleListPage(page,request);
    }

    /**
     * @title findSimpleList
     * @description 查询数据列表
     * @author bicycle
     * @updateTime 2021/4/3 0003 21:36
     */
    public List<Role> findSimpleList(PageData pd) {
        return this.baseMapper.findSimpleList(pd);
    }

    /**
     * @title findList
     * @description 查询数据列表
     * @author bicycle
     * @updateTime 2021/4/3 0003 21:36
     */
    public List<Role> findList(Role role) {
        QueryWrapper queryWrapper = new QueryWrapper();
        if (Verify.verifyIsNotNull(role.getName())) {
            queryWrapper.like("name", role.getName());
        }
        if (Verify.verifyIsNotNull(role.getShortName())) {
            queryWrapper.like("short_name", role.getShortName());
        }
        if (Verify.verifyIsNotNull(role.getStatus())) {
            queryWrapper.eq("status", role.getStatus());
        }
        return this.list(queryWrapper);
    }

    @Override
    public void saveOrUpdate(long userId, PageData pd) {
        Role role = new Role();
        long roleId = pd.containsKey("id") ? NumberUtils.toLong(String.valueOf(pd.get("role_id"))) : 0;
        String name = pd.get("name").toString();
        role.setName(name);
        role.setShortName(name);
        if (roleId <= 0) {
            role.setStatus(Role.STATUS_OK);
            role.setType(Role.TYPE_VEHICLE_SHOP);
            role.setCreateUser(userId);
            this.save(role);
        } else {
            role.setUpdateTime(new Date());
            role.setUpdateUser(userId);
            this.updateById(role);
        }

        String[] ids = pd.get("nemuIds").toString().split(",");
//        pd.put("menu_ids", Arrays.asList(ids));
        if (roleId > 0) roleMenuService.delRoleMenu(pd);
        List<RoleMenu> list = new ArrayList<RoleMenu>();
        for (int i = 0; i < ids.length; i++) {
            RoleMenu roleMenu = new RoleMenu();
            //主键id
            roleMenu.setMenuId(NumberUtils.toLong(ids[i]));
            roleMenu.setRoleId(role.getId());
            roleMenu.setCreateUser(userId);
            list.add(roleMenu);
        }
        roleMenuService.saveBatch(list);
    }

    @Override
    public Role getUserRole(Long userId) {
        return this.baseMapper.getUserRole(userId);
    }

}