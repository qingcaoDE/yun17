package com.hw.supere.service.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.exception.MyException;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.datahandle.PageData;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.supere.vo.system.SystemUserEasyVO;

import java.util.List;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName IUserService
 * @Description
 * @createTime 2021/4/3 0003 21:30
 */
public interface UserService extends IService<SystemUser> {

	//查询数据分页列表
	IPage<SystemUser> findListPage(QueryRequest request);

	/**
	 * @Description (根据商户id集合获取对应用户列表)
	 * @Date 2023/4/14 14:42
	 * @param merchantsIds
	 * @param pageNum
	 * @param pageSize
	 * @Return com.hw.core.web.page.TableDataInfo<com.hw.core.entity.system.SystemUser>
	 * @Throws
	 * @Author hewen
	 */
	TableDataInfo<SystemUserEasyVO> getListByMerchantsIds(List<Long> merchantsIds, int pageNum, int pageSize);

	List<SystemUser> findList(SystemUser user);

	/**
	 * @Description (根据用户获取所有对于商户id)
	 * @Date 2023/1/12 17:21
	 * @param id
	 * @Return java.util.List<java.lang.Long>
	 * @Throws
	 * @Author hewen
	 */
	List<Long> getAllMerchants(Long id);

	/**
	 * @description 新增用户
	 * @title createUser
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 21:39
	 */
	void createUser(SystemUser user) throws MyException;

	/**
	 * @Description (修改用户)
	 * @Date 2022/12/1 17:33
	 * @param user
	 * @Return com.hw.entity.MyResponse
	 * @Throws
	 * @Author hewen
	 */
	Response edit(SystemUser user);

	/**
	 * @description 修改用户
	 * @title updateUser
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 21:39
	 */
	void updateUser(SystemUser user) throws MyException;
	//删除用户

	void deleteUsers(String[] userIds);
	//查询用户详情

	PageData findUserInfo(PageData pd);

	//查询用户角色信息

	List<Role> findUserRoleList(PageData pd);
	//更新密码

	void updatePwd(SystemUser user);

	//更新权限

	void updateAuth(PageData pd);

	/**
	 * @Description (查询厂家信息列表)
	 * @Date 2022/11/29 9:16
	 * @Return com.hw.web.page.TableDataInfo<com.hw.entity.system.SystemUser>
	 * @Throws
	 * @Author hewen
	 */
	TableDataInfo<SystemUser> getManufactorList(String name, String loginName,
	                                            String phone, Integer status,
	                                            int pageNum, int pageSize);

}
