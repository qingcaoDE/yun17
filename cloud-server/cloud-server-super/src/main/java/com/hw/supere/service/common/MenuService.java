package com.hw.supere.service.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.Menu;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.supere.vo.system.RouterVo;

import java.util.List;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName IMenuService
 * @Description 
 * @createTime 2021/4/3 0003 21:27
 */
public interface MenuService extends IService<Menu> {

    //查询数据分页列表
    IPage<Menu> findListPage(Menu menu, QueryRequest request);

    /**
     * @Description (根据用户ID查询菜单树信息)
     * @Date 2023/1/13 16:04
     * @param userId
     * @Return java.util.List<SysMenu>
     * @Throws
     * @Author hewen
     */
    List<Menu> selectMenuTreeByUserId(Long userId);

    /**
     * @Description (构建前端路由所需要的菜单)
     * @Date 2023/1/13 15:58
     * @param menus
     * @Return java.util.List<RouterVo>
     * @Throws
     * @Author hewen
     */
    List<RouterVo> buildMenus(List<Menu> menus);

    /**
     * @Description 获取权限
     * @Date 2023/6/7 15:48
     * @param userId
     * @Return java.util.List<java.lang.String>
     * @Throws
     * @Author hewen       
     */
    List<String> getPermissions(Long userId);

}