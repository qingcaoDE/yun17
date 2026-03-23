package com.hw.supere.service.common.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Lists;
import com.hw.common.core.entity.common.*;
import com.hw.common.core.exception.MyException;
import com.hw.common.core.exception.RollbackException;
import com.hw.common.core.utils.bean.SecurityUtils;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.datahandle.PageData;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.utils.verify.Verify;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.supere.configure.Md5PasswordEncoder;
import com.hw.supere.mapper.common.UserMapper;
import com.hw.supere.service.common.UserService;
import com.hw.supere.vo.system.SystemUserEasyVO;
import com.hw.system.api.RemoteSmsService;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @author bicycle
 * @version 1.0.0
 * @ProjectName UserServiceImpl
 * @Description
 * @createTime 2021/4/3 0003 21:38
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, SystemUser> implements UserService {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private Md5PasswordEncoder md5PasswordEncoder;

	@Resource
	private RemoteSmsService remoteSmsService;

	/**
	 * @title findListPage
	 * @description 查询信息分页列表
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 21:38
	 */
	@Override
	public IPage<SystemUser> findListPage(QueryRequest request) {
		Page<SystemUser> page = new Page<>(request.getPageNum(), request.getPageSize());
		return this.baseMapper.findListPage(page, request);
	}

	@Override
	public TableDataInfo<SystemUserEasyVO> getListByMerchantsIds(List<Long> merchantsIds, int pageNum, int pageSize) {
		TableDataInfo<SystemUserEasyVO> dataInfo = new TableDataInfo<>();
		IPage<SystemUserEasyVO> iPage = this.baseMapper.getListByMerchantsIds(merchantsIds, QueryRequest.getPage(pageNum, pageSize));
		dataInfo.setDataPage(iPage);
		return dataInfo.success();
	}

	/**
	 * @title findList
	 * @description 查询数据列表
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 21:39
	 */
	@Override
	public List<SystemUser> findList(SystemUser user) {
		return this.baseMapper.findList(user);
	}

	@Override
	public List<Long> getAllMerchants(Long id) {
		List<Long> longs = new ArrayList<>();
		SystemUser entity = this.getById(id);
		if (entity == null) {
			longs.add(-1L);
			return longs;
		}
		//非平台用户 别想获取数据
		if (entity.getPlatformType() != SystemUser.PLATFORM_TYPE_PLATFORM) {
			longs.add(-1L);
			return longs;
		}
		if (entity.getAreaType() == null) {
			longs.add(-1L);
			return longs;
		}
		if (entity.getAreaType() == 1) {
			//获取用户所有管理商户集合
			return longs;
		} else {
			return longs;
		}
	}

	@Override
	@Transactional
	public void createUser(SystemUser user) throws MyException {
		// 创建用户
		user.setStatus(SystemUser.STATUS_OK);
		user.setType(0);
		user.setPwdErrorNum(0);
		user.setLoginPassword(md5PasswordEncoder.encode(user.getLoginPassword()));
		//处理数据权限
		long createUser = SecurityUtils.getUserId();
		user.setCreateTime(new Date());
		user.setCreateUser(createUser);
		boolean save = save(user);
		if (!save) {
			throw new MyException("添加用户失败");
		}

		//保存角色
		UserRole userRole = new UserRole();
		userRole.setRoleId(user.getRoleId());
		userRole.setUserId(user.getId());
		userRole.setCreateUser(createUser);

		//获取存储的对象user
		SystemUser saveUser = getOne(new LambdaQueryWrapper<SystemUser>()
				.eq(SystemUser::getLoginName, user.getLoginName())
				.eq(SystemUser::getStatus, SystemUser.STATUS_OK));
		//保存管理区域
		List<UserManagerRegion> userManagerRegionList = Lists.newArrayList();
		Date date = new Date();
		Long sysUserId = Optional.ofNullable(saveUser).isPresent() ? saveUser.getId() : null;
		user.getRegions().forEach(str -> {
			UserManagerRegion userManagerRegion = new UserManagerRegion();
			userManagerRegion.setCreateTime(date);
			userManagerRegion.setUpdateTime(date);
			userManagerRegion.setOperateUser(createUser);
			userManagerRegion.setRegion(str.getAreaName());
			userManagerRegion.setRegionCode(str.getAreaType());
			userManagerRegion.setStatus(UserManagerRegion.STATUS_OK);
			userManagerRegion.setSysUserId(sysUserId);
			userManagerRegionList.add(userManagerRegion);
		});
		//用户商户类型联合操作
		if (user.getMerchantTypes().size() > 0) {
			List<UnSuserMtype> suserMtypes = new ArrayList<>();
			List<Integer> merchantTypes = user.getMerchantTypes();
			for (Integer merchantType : merchantTypes) {
				UnSuserMtype mtype = new UnSuserMtype();
				mtype.setUserId(sysUserId);
				mtype.setMerchantType(merchantType);
				suserMtypes.add(mtype);
			}
		}
		//管理商户合集
		if (user.getMerchants().size() > 0) {
			List<UnSuserMerchants> list = new ArrayList<>();
			List<Long> merchants = user.getMerchants();
			for (Long aLong : merchants) {
				UnSuserMerchants mtype = new UnSuserMerchants();
				mtype.setUserId(sysUserId);
				mtype.setMerchantsId(aLong);
				list.add(mtype);
			}
		}

	}

	@Override
	@Transactional
	public Response edit(SystemUser entity) {
		SystemUser user = this.getById(entity.getId());
		if (!Optional.ofNullable(user).isPresent()) {
			return Response.error("数据不存在");
		}
		//先清除原有用户的角色
		//针对密码进行处理,如果密码不为空怎进行更新
		if (StringUtils.isNotEmpty(entity.getLoginPassword())) {
			entity.setLoginPassword(md5PasswordEncoder.encode(entity.getLoginPassword()));
		}
		//操作者id
		long longUserId = SecurityUtils.getUserId();
		entity.setUpdateTime(new Date());
		entity.setUpdateUser(longUserId);
		//更新用户
		boolean update = this.updateById(entity);
		if (!update) {
			throw new RollbackException("修改用户失败");
		}
		//保存角色
		UserRole userRole = new UserRole();
		userRole.setRoleId(entity.getRoleId());
		userRole.setUserId(entity.getId());
		userRole.setCreateUser(longUserId);
		//删除该用户的管理区域
		//重新添加，保存管理区域
		List<UserManagerRegion> userManagerRegionList = Lists.newArrayList();
		if (entity.getRegions() != null && entity.getRegions().size() > 0) {
			entity.getRegions().forEach(str -> {
				UserManagerRegion userManagerRegion = new UserManagerRegion();
				userManagerRegion.setCreateTime(new Date());
				userManagerRegion.setUpdateTime(new Date());
				userManagerRegion.setOperateUser(longUserId);
				userManagerRegion.setRegion(str.getAreaName());
				userManagerRegion.setRegionCode(str.getAreaType());
				userManagerRegion.setStatus(UserManagerRegion.STATUS_OK);
				userManagerRegion.setSysUserId(entity.getId());
				userManagerRegionList.add(userManagerRegion);
			});
			if (userManagerRegionList.size() > 0) {
			}
		}
		//非区域账号
		if (entity.getAreaType() == 0) {
			//删除关联商户类型
			//删除关联商户
		} else {
			//用户商户类型联合操作
			if (entity.getMerchantTypes() != null && entity.getMerchantTypes().size() > 0) {
				//删除关联商户类型
				List<UnSuserMtype> suserMtypes = new ArrayList<>();
				List<Integer> merchantTypes = entity.getMerchantTypes();
				for (Integer merchantType : merchantTypes) {
					UnSuserMtype mtype = new UnSuserMtype();
					mtype.setUserId(entity.getId());
					mtype.setMerchantType(merchantType);
					suserMtypes.add(mtype);
				}
			}

			//管理商户合集
			if (entity.getMerchants() != null && entity.getMerchants().size() > 0) {
				//删除关联商户
				List<UnSuserMerchants> list = new ArrayList<>();
				List<Long> merchants = entity.getMerchants();
				for (Long aLong : merchants) {
					UnSuserMerchants mtype = new UnSuserMerchants();
					mtype.setUserId(entity.getId());
					mtype.setMerchantsId(aLong);
					list.add(mtype);
				}
			}
		}
		return Response.success("修改成功");
	}

	@Override
	@Transactional
	public void updateUser(SystemUser pu) throws MyException {

		SystemUser user = getById(pu.getId());
		if (user == null) {
			throw new MyException("用户id不能为空");
		}
		if (StringUtils.isNoneBlank(pu.getLoginPassword())) {
			user.setLoginPassword(passwordEncoder.encode(pu.getLoginPassword()));
		}
		if (StringUtils.isNoneBlank(pu.getName())) {
			user.setName(pu.getName());
		}
		if (StringUtils.isNoneBlank(pu.getPhone())) {
			user.setPhone(pu.getPhone());
		}

		// 更新用户
		long updateUser = SecurityUtils.getUserId();
		user.setUpdateTime(new Date());
		user.setUpdateUser(updateUser);
		boolean update = updateById(user);
		if (!update) {
			throw new MyException("修改用户失败");
		}

		if (pu.getRoleId() != null && pu.getRoleId() > 0) {
			QueryRequest queryRequest = new QueryRequest();
			queryRequest.addParam("userId", pu.getId());
		}
		if (pu.getSiteId() != null && pu.getSiteId() > 0) {
			QueryRequest queryRequest = new QueryRequest();
			queryRequest.addParam("userId", pu.getId());
		}

	}

	/**
	 * @title deleteUsers
	 * @description 生成信息
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 21:39
	 */
	@Override
	@Transactional
	public void deleteUsers(String[] ids) {
		List<String> list = Arrays.asList(ids);
		removeByIds(list);
		//删除关联组织
		QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
		queryWrapper.in("user_id", list);
		//删除用户角色关联
	}

	/**
	 * @title updatePwd
	 * @description 更新密码
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 21:39
	 */
	@Transactional
	public void updatePwd(SystemUser user) {
		String[] ids = user.getIds().split(",");
		List<SystemUser> list = new ArrayList<SystemUser>();
		for (String id : ids) {
			SystemUser u = new SystemUser();
			u.setId(NumberUtils.toLong(id));
			u.setLoginPassword(md5PasswordEncoder.encode(user.getLoginPassword()));
			u.setUpdateTime(new Date());
			list.add(u);
			System.out.println("##:" + JSON.toJSONString(u));
		}
		updateBatchById(list);
	}

	/**
	 * 查询用户详情
	 *
	 * @param pd
	 * @return
	 */
	public PageData findUserInfo(PageData pd) {
		return this.baseMapper.findUserInfo(pd);
	}

	/**
	 * 查询用户角色信息
	 *
	 * @param pd
	 * @return
	 */
	public List<Role> findUserRoleList(PageData pd) {
		return this.baseMapper.findUserRoleList(pd);
	}

	/**
	 * @title updateAuth
	 * @description 更新权限
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 21:40
	 */
	public void updateAuth(PageData pd) {
		Long userId = SecurityUtils.getUserId();
		String[] roleIds = pd.get("role_ids").toString().split(",");
		//删除用户角色表。
		pd.put("user_id", pd.get("id"));
		pd.put("role_ids", Arrays.asList(roleIds));
		this.baseMapper.delUserRole(pd);
		if (Verify.verifyIsNotNull(pd.get("role_ids"))) {
			String id = pd.get("id").toString();
			List<UserRole> list = new ArrayList<UserRole>();
			//执行保存
			for (String roleId : roleIds) {
				UserRole userRole = new UserRole();
				//主键id
				userRole.setRoleId(NumberUtils.toLong(roleId));
				userRole.setUserId(NumberUtils.toLong(id));
				userRole.setCreateUser(userId);
				list.add(userRole);
			}
		}

	}

	@Override
	public TableDataInfo<SystemUser> getManufactorList(String name, String loginName, String phone,
	                                                   Integer status,
	                                                   int pageNum, int pageSize) {
		List<Long> merchants = this.getAllMerchants(SecurityUtils.getUserId());
		TableDataInfo<SystemUser> dataInfo = new TableDataInfo<>();
		//中控厂家
		IPage<SystemUser> page = this.baseMapper.getManufactorList(QueryRequest.getPage(pageNum, pageSize),
				SystemUser.CENTRAL_CONTROL_MANUFACTURER,
				SystemUser.PLATFORM_TYPE_MANUFACTURER,
				SystemUser.STATUS_DEL,
				name, loginName, phone, status, merchants);
		dataInfo.setDataPage(page);
		return dataInfo.success();
	}

}