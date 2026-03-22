package com.hw.auth.manager;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.hw.auth.mapper.LoginRecordMapper;
import com.hw.auth.mapper.UserMapper;
import com.hw.common.core.entity.common.LoginRecord;
import com.hw.common.core.entity.common.Menu;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.vo.system.LoginUser;
import org.apache.commons.lang3.StringUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description (用户管理)
 * @createTime 2021/4/3 0003 19:09
 */
@Service
public class UserManager {

    @Resource
    private UserMapper userMapper;

    @Resource
    private LoginRecordMapper loginRecordMapper;

    /**
     * @description 查询用户详情
     * @updateTime 2021/4/3 0003 19:09
     */
    public LoginUser getUserInfo(String loginName,
                                 Integer platformType) {
        LoginUser userInfo = userMapper.getUserInfo(loginName, platformType);
        if(userInfo == null){
            return null;
        }
        getUserPermissionsRoles(userInfo);
        return userInfo;
    }

    public LoginUser getUserInfo(String loginName) {
        return userMapper.getUserInfo(loginName, null);
    }


    /**
     * @Description 获取用户角色和权限
     * @Date 2023/5/30 16:45
     * @param userInfo
     * @Return void
     * @Throws
     * @Author hewen
     */
    public void getUserPermissionsRoles(LoginUser userInfo) {
        Long userId = Long.valueOf(userInfo.getId());
        List<Role> roles = userMapper.getUserRoles(userId);
        boolean admin = false;
        for (Role role : roles) {
            if (role.getType() == 0) {
                admin = true;
                List<String> list = new LinkedList<>();
                list.add("admin");
                userInfo.setRoles(list);
            }
        }
        if (!admin) {
            List<String> roleList = roles.stream().map(e -> e.getType().toString()).collect(Collectors.toList());
            userInfo.setRoles(roleList);
        }
        if (admin) {
            userInfo.setPermissions(Collections.singletonList("*"));
        } else {
            List<Menu> permissions = userMapper.getUserPermissions(userId);
            List<String> list = permissions.stream().map(Menu::getPermission).collect(Collectors.toList());
            userInfo.setPermissions(list);
        }
    }

    /**
     * @Description (日志记录)
     * @Date 2023/3/18 11:14
     * @param loginRecord
     * @Return void
     * @Throws
     * @Author hewen
     */
    @Async
    public void syncAddLoginLog(LoginRecord loginRecord) {
        loginRecordMapper.insert(loginRecord);
    }

    public int getLoginLogCount(String userId) {
        if (StringUtils.isBlank(userId)) {
            return 0;
        }
        LambdaUpdateWrapper<LoginRecord> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(LoginRecord::getUserId, userId);
        return Math.toIntExact(loginRecordMapper.selectCount(wrapper));
    }

}
