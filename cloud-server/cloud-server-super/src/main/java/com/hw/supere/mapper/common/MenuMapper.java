package com.hw.supere.mapper.common;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.entity.common.Menu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName MenuMapper
 * @Description 
 * @createTime 2021/4/3 0003 21:26
 */
public interface MenuMapper extends BaseMapper<Menu> {

    //查询数据分页列表
    IPage<Menu> findListPage(Page page, @Param("obj") Menu menu);

    /**
     * @title: findList
     * @description: 查询菜单列表
     * @author: bicycle
     * @date: 2021/3/9 0009 23:07
     */
    List<Menu> findSimpleList(Menu menu);

    /**
     * @Description (根据平台类型查询菜单)
     * @Date 2023/1/14 12:50
     * @param type
     * @Return java.util.List<com.hw.entity.system.Menu>
     * @Throws
     * @Author hewen
     */
    List<Menu> selectMenuTreeAll(@Param("platformType") Integer platformType, @Param("type") Integer type);

    List<Menu> selectMenuTreeAll(@Param("platformType") Integer platformType);

    /**
     * @Description (根据用户ID查询菜单)
     * @Date 2023/1/14 12:50
     * @param type
     * @param userId 用户ID
     * @Return java.util.List<com.hw.entity.system.Menu>
     * @Throws
     * @Author hewen
     */
    List<Menu> selectMenuTreeByUserId(@Param("platformType") Integer type, @Param("userId") Long userId);

}