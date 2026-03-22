package com.hw.auth.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hw.common.core.entity.common.Menu;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.vo.system.LoginUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @ProjectName UserMapper
 * @author Administrator
 * @version 1.0.0
 * @Description
 * @createTime 2021/4/3 0003 19:12
 */
public interface UserMapper extends BaseMapper<SystemUser> {

    //查询用户信息
    LoginUser getUserInfo(@Param("loginName") String loginName,
                          @Param("platformType") Integer platformType);

    //查询用户权限集合
    List<Menu> getUserPermissions(Long userId);

    //查询用户角色集合
    List<Role> getUserRoles(Long userId);

}
