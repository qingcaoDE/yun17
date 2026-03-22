package com.hw.supere.service.common.impl;

import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.Menu;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.supere.mapper.common.MenuMapper;
import com.hw.supere.service.common.IRoleService;
import com.hw.supere.service.common.MenuService;
import com.hw.supere.service.common.UserService;
import com.hw.supere.vo.system.RouterVo;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName MenuServiceImpl
 * @Description
 * @createTime 2021/4/3 0003 21:33
 */
@Slf4j
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {

    @Resource
    private IRoleService roleService;

    @Resource
    private UserService userService;

    public IPage<Menu> findListPage(Menu menu, QueryRequest request) {
        Page<Role> page = new Page<>(request.getPageNum(), request.getPageSize());
        return this.baseMapper.findListPage(page, menu);
    }

    //组装为树形结构
    @NotNull
    private List<Tree<Long>> buildTree(List<Menu> menuList) {
        return TreeUtil.build(menuList, 0L, (object, tree) -> {
            tree.setId(object.getId());//必填属性
            tree.setParentId(object.getParentId());//必填属性
            tree.setName(object.getName());
            tree.setWeight(object.getLevelNum());
            tree.putExtra("icon", object.getIcon());
            tree.putExtra("path", object.getPath());
            tree.putExtra("type", object.getType());
            tree.putExtra("permission", object.getPermission());
            tree.putExtra("label", object.getName());
            tree.putExtra("keepAlive", object.getKeepAlive());
        });
    }

    @Override
    public List<Menu> selectMenuTreeByUserId(Long userId) {
        SystemUser systemUser = userService.getById(userId);
        Integer platformType = systemUser.getPlatformType();
        //非超管下全部更改为商户端
        if (platformType != Menu.PLATFORM_TYPE_SUPER) {
            platformType = Menu.PLATFORM_TYPE_MERCHANTS;
        }
        List<Menu> menus = this.baseMapper.selectMenuTreeByUserId(platformType, userId);
        return getChildPerms(menus, 0);
    }

    /**
     * 根据父节点的ID获取所有子节点
     * @param list
     * @param parentId
     * @return
     */
    private List<Menu> getChildPerms(List<Menu> list, int parentId) {
        List<Menu> returnList = new ArrayList<>();
        for (Menu t : list) {
            // 一、根据传入的某个父节点ID,遍历该父节点的所有子节点
            if (t.getParentId() == parentId) {
                recursionFn(list, t);
                returnList.add(t);
            }
        }
        return returnList;
    }

    /**
     * 递归列表
     * @param list
     * @param t
     */
    private void recursionFn(List<Menu> list, Menu t) {
        // 得到子节点列表
        List<Menu> childList = getChildList(list, t);
        t.setChildren(childList);
        for (Menu tChild : childList) {
            if (hasChild(list, tChild)) {
                recursionFn(list, tChild);
            }
        }
    }

    /**
     * 判断是否有子节点
     * @param list
     * @param t
     * @return
     */
    private boolean hasChild(List<Menu> list, Menu t) {
        return getChildList(list, t).size() > 0;
    }

    /**
     * 得到子节点列表
     * @param list
     * @param t
     * @return
     */
    private List<Menu> getChildList(List<Menu> list, Menu t) {
        List<Menu> menus = new ArrayList<>();
        for (Menu n : list) {
            if (n.getParentId().longValue() == t.getId().longValue()) {
                menus.add(n);
            }
        }
        return menus;
    }

    @Override
    public List<RouterVo> buildMenus(List<Menu> menus) {
        List<RouterVo> routers = new LinkedList<>();
        for (Menu menu : menus) {
            RouterVo router = new RouterVo();
            router.setName(menu.getName());
            router.setIcon(menu.getIcon());
            router.setPath(menu.getPath());
            router.setPermission(menu.getPermission());
            List<Menu> cMenus = menu.getChildren();
            if (!cMenus.isEmpty() && 0 == menu.getType()) {
                router.setChildren(buildMenus(cMenus));
            }
            routers.add(router);
        }
        return routers;
    }

    @Override
    public List<String> getPermissions(Long userId) {
        SystemUser systemUser = userService.getById(userId);
        Role userRole = roleService.getUserRole(userId);
        if (userRole.getType() == 0) {
            return Collections.singletonList("admin");
        }
        Integer platformType = systemUser.getPlatformType();
        //非超管下全部更改为商户端
        if (platformType != Menu.PLATFORM_TYPE_SUPER) {
            platformType = Menu.PLATFORM_TYPE_MERCHANTS;
        }
        List<Menu> menus = this.baseMapper.selectMenuTreeByUserId(platformType, userId);
        return menus.stream().map(Menu::getPermission).collect(Collectors.toList());
    }


}