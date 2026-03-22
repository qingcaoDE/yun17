package com.hw.supere.service.common.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.constants.SmsCodeTypeConstants;
import com.hw.common.core.dto.OrganizationReq;
import com.hw.common.core.entity.common.Role;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.entity.common.Merchants;
import com.hw.common.core.entity.common.MerchantsAccount;
import com.hw.common.core.entity.common.UserRole;
import com.hw.common.core.enums.merchants.MerchantsTypeEnum;
import com.hw.common.core.exception.RollbackException;
import com.hw.common.core.utils.bean.SecurityUtils;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.utils.export.ExcelUtil;
import com.hw.common.core.utils.sms.SmsMsgUtil;
import com.hw.common.core.utils.verify.MoneyUtil;
import com.hw.common.core.vo.MerchantsVo;
import com.hw.common.core.vo.common.UserAreaTypesVO;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.supere.configure.Md5PasswordEncoder;
import com.hw.supere.mapper.common.MerchantsMapper;
import com.hw.supere.service.common.IMerchantsService;
import com.hw.supere.service.common.IRoleService;
import com.hw.supere.service.common.UserService;
import com.hw.supere.vo.merchants.excel.MerchantsExcelVO;
import com.hw.supere.vo.statistics.StatisticsMerchantsVo;
import com.hw.supere.vo.system.AreaVO;
import com.hw.system.api.RemoteSmsService;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.*;

/**
 * 商户（车行）(TMerchants)表服务实现类
 *
 * @author caineng
 * @since 2022-05-23 11:16:49
 */
@Service
public class MerchantsServiceImpl extends ServiceImpl<MerchantsMapper, Merchants> implements IMerchantsService {

	@Resource
	private UserService userService;

	@Resource
	private IRoleService roleService;

	@Resource
	private Md5PasswordEncoder md5PasswordEncoder;

	@Resource
	private RemoteSmsService remoteSmsService;

	@Override
	public IPage<MerchantsVo> findMerchantsListPage(MerchantsVo merchantsVo) {
		List<Long> merchants = userService.getAllMerchants(SecurityUtils.getUserId());
		IPage<MerchantsVo> iPage = this.baseMapper.findMerchantsListPage(
				QueryRequest.getPage(merchantsVo.getPageNum(), merchantsVo.getPageSize()),
				merchantsVo, merchants);
		return iPage;
	}

	@Override
	public void exportExcel(MerchantsVo merchantsVo, HttpServletResponse response) {
		IPage<MerchantsVo> merchantsListPage = this.findMerchantsListPage(merchantsVo);
		List<MerchantsVo> records = merchantsListPage.getRecords();
		List<MerchantsExcelVO> list = new ArrayList<>();
		for (MerchantsVo record : records) {
			MerchantsExcelVO vo = new MerchantsExcelVO();
			vo.setName(record.getName());
			vo.setMerchantsType(MerchantsTypeEnum.getName(record.getAccountType()));
			if (record.getMerchantsNature() != null) {
				switch (record.getMerchantsNature()) {
					case 1 -> vo.setMerchantsNature("企业");
					case 2 -> vo.setMerchantsNature("个体工商户");
				}
			}
			vo.setAccount(record.getAccount());
			vo.setTaxationNo(record.getTaxationNo());
			if (StringUtils.isNotBlank(record.getBusinessLicense())) {
				try {
					vo.setBusinessLicense(new URL(record.getBusinessLicense()));
				} catch (MalformedURLException e) {
					e.printStackTrace();
				}
			}
			vo.setPhone(record.getPhone());
			vo.setResponsibleIdcard(record.getResponsibleIdcard());
			vo.setResponsibleName(record.getResponsibleName());
			vo.setProvince(record.getProvince());
			vo.setCity(record.getCity());
			vo.setDistrict(record.getDistrict());
			vo.setAddress(record.getAddress());
			vo.setBalance(MoneyUtil.divide100(record.getWxBalance() + record.getAliBalance()));
			vo.setWxBalance(MoneyUtil.divide100(record.getWxBalance()));
			vo.setAliBalance(MoneyUtil.divide100(record.getAliBalance()));
			switch (record.getStatus()) {
				case 0 -> vo.setStatusName("不可用");
				case 1 -> vo.setStatusName("正常");
			}
			switch (record.getWithdrawMoneyStatus()) {
				case 0 -> vo.setWithdrawMoneyStatusName("已冻结");
				case 1 -> vo.setWithdrawMoneyStatusName("正常");
			}
			vo.setCreateTime(record.getCreateTime());
			list.add(vo);
		}
		ExcelUtil.autoExport(response, "商户列表", list);
	}

	@Override
	public IPage<MerchantsVo> findMerchantsAccountListPage(QueryRequest request) {
		Page<MerchantsVo> page = new Page<>(request.getPageNum(), request.getPageSize());
		return this.baseMapper.findMerchantsAccountListPage(page, request);
	}

	@Override
	public List<StatisticsMerchantsVo> getStatisticMerchants(QueryRequest request) {
		return this.baseMapper.getStatisticMerchants(request);
	}

	@Override
	public TableDataInfo<AreaVO> getListByUserArea(List<Integer> merchantTypes, List<UserAreaTypesVO> areaTypeList, int pageNum, int pageSize) {
		TableDataInfo<AreaVO> dataInfo = new TableDataInfo<>();
		dataInfo.setTotal(areaTypeList.size());
		//全部查询 以省份为分组单位
		boolean allFind = false;
		for (UserAreaTypesVO vo : areaTypeList) {
			//全国
			if (vo.getAreaType() == 1) {
				allFind = true;
				break;
			}
		}
		if (allFind) {
			LambdaQueryWrapper<Merchants> wrapper = new LambdaQueryWrapper<>();
			wrapper.select(Merchants::getProvince);
			wrapper.ne(Merchants::getStatus, 2);
			wrapper.in(Merchants::getMerchantsType, merchantTypes);
			wrapper.groupBy(Merchants::getProvince);
			//省份合集
			List<String> provinces = this.listObjs(wrapper, o -> (String) o);
			//重新赋值总数
			dataInfo.setTotal(provinces.size());
			List<AreaVO> voList = new ArrayList<>();
			if (provinces.size() > 0) {
				for (int i = (pageNum - 1) * pageSize; i < pageNum * pageSize && i < provinces.size(); i++) {
					AreaVO vo = new AreaVO();
					String p = provinces.get(i);
					vo.setAreaName(p);
					vo.setUserAreaList(this.baseMapper.getListByAreaTypeAndMerchantTypes(p, null, merchantTypes));
					voList.add(vo);
				}
			}
			dataInfo.setData(voList);
		} else {
			List<AreaVO> voList = new ArrayList<>();
			//手动分页
			for (int i = (pageNum - 1) * pageSize; i < pageNum * pageSize && i < areaTypeList.size(); i++) {
				AreaVO vo = new AreaVO();
				UserAreaTypesVO typesVO = areaTypeList.get(i);
				vo.setAreaName(typesVO.getAreaName());
				//省份
				if (typesVO.getAreaType() == 2) {
					vo.setUserAreaList(this.baseMapper.getListByAreaTypeAndMerchantTypes(typesVO.getAreaName(), null, merchantTypes));
				}
				//城市
				else if (typesVO.getAreaType() == 3) {
					vo.setUserAreaList(this.baseMapper.getListByAreaTypeAndMerchantTypes(null, typesVO.getAreaName(), merchantTypes));
				}
				voList.add(vo);
			}
			dataInfo.setData(voList);
		}
		return dataInfo.success("获取成功");
	}

	@Override
	@Transactional
	public Response add(MerchantsVo vo) {
		//随机密码
		String pwd = RandomStringUtils.randomNumeric(6);
		vo.setPass(pwd);
		//判断商户是否存在
		int merchantCount = (int) this.count(new LambdaQueryWrapper<Merchants>()
				.eq(Merchants::getName, vo.getName())
				.ne(Merchants::getStatus, Merchants.STATUS_DEL));
		if (merchantCount > 0) {
			return Response.error("该商户已经存在！");
		}
//        if(vo.getAccountType() == Merchants.MERCHANTS_TYPE_DEF ||
//                vo.getAccountType() == Merchants.MERCHANTS_TYPE_AGENT){
//            LambdaQueryWrapper<Merchants> wrapper = new LambdaQueryWrapper<>();
//            //直营 代理商
//            wrapper.in(Merchants::getMerchantsType, Merchants.MERCHANTS_TYPE_DEF, Merchants.MERCHANTS_TYPE_AGENT);
//            wrapper.eq(Merchants::getCity, vo.getCity());
//            long l = this.count(wrapper);
//            if (l > 0) {
//                return MyResponse.error("同个城市仅可新增一个直营或一个代理商！");
//            }
//        }
		int taxationNoCount = (int) this.count(new LambdaQueryWrapper<Merchants>()
				.eq(Merchants::getTaxationNo, vo.getTaxationNo())
				.ne(Merchants::getStatus, Merchants.STATUS_DEL));
		if (taxationNoCount > 0) {
			return Response.error("信用代码已经存在！");
		}
		//校验账号是否存在
		int count = (int) userService.count(new LambdaQueryWrapper<SystemUser>()
				.eq(SystemUser::getLoginName, vo.getAccount())
				.eq(SystemUser::getStatus, SystemUser.STATUS_OK));
		if (count > 0) {
			return Response.error("该账号已存在！");
		}
		long userId = SecurityUtils.getUserId();
		//组织id
		String organizationId = "1";
		OrganizationReq organizationReq = new OrganizationReq();
		organizationReq.setOrganizationType(vo.getMerchantsNature());
		organizationReq.setOrganizationUserIdCard(vo.getResponsibleIdcard());
		organizationReq.setOrganizationUserName(vo.getContact());
		organizationReq.setOrganizationUserId(vo.getResponsibleIdcard());
		organizationReq.setOrganizationName(vo.getName());
		organizationReq.setOrganizationIdNumber(vo.getTaxationNo());
		//创建商户
		Merchants merchants = new Merchants();
		BeanUtils.copyProperties(vo, merchants);
		merchants.setCreateTime(new Date());
		merchants.setMerchantsType(vo.getAccountType());
		merchants.setUpdateTime(new Date());
		merchants.setStatus(Merchants.STATUS_OK);
		merchants.setOrganizationId(organizationId);
		merchants.setOperatorUser(userId);
		merchants.setResponsibleName(merchants.getContact());
		//存商户信息
		boolean save = this.save(merchants);
		if (!save) {
			throw new RollbackException("创建商户失败");
		}
		//创建商户账户
		MerchantsAccount mWX = new MerchantsAccount();
		mWX.setDefault();
		mWX.setMerchantsId(merchants.getId());
		mWX.setMerchantsName(merchants.getName());
		mWX.setAccountType(MerchantsAccount.ACCOUNT_TYPE_WX);
		mWX.setOperatorUser(userId);

		MerchantsAccount mAli = new MerchantsAccount();
		mAli.setDefault();
		mAli.setMerchantsId(merchants.getId());
		mAli.setMerchantsName(merchants.getName());
		mAli.setAccountType(MerchantsAccount.ACCOUNT_TYPE_ALI);
		mAli.setOperatorUser(userId);

		//创建用户
		SystemUser systemUser = new SystemUser();
		systemUser.setMerchantsId(merchants.getId());
		systemUser.setMerchantsAccountType(vo.getAccountType());
		systemUser.setType(SystemUser.MAIN_ACCOUNT); //主键号管理者
		systemUser.setLoginName(vo.getAccount());
		systemUser.setLoginPassword(md5PasswordEncoder.encode(vo.getPass()));
		systemUser.setName(merchants.getName());
		systemUser.setPhone(vo.getPhone());
		systemUser.setStatus(SystemUser.STATUS_OK);
		systemUser.setCreateTime(new Date());
		systemUser.setUpdateTime(new Date());
		systemUser.setCreateUser(userId);
		systemUser.setUpdateUser(userId);

		Role role = new Role();
		role.setType(Role.TYPE_VEHICLE_SHOP_MASTER);
		role.setName("商户" + merchants.getName() + "管理员");
		role.setShortName(merchants.getName() + "商管");
		role.setRemark("商户管理员");
		role.setCreateTime(new Date());
		role.setUpdateTime(new Date());
		role.setStatus(Role.STATUS_OK);
		role.setCreateUser(userId);
		role.setUpdateUser(userId);
		//查询商户
		Merchants saveMerchants = this.getOne(new LambdaQueryWrapper<Merchants>()
				.eq(Merchants::getName, merchants.getName())
				.eq(Merchants::getStatus, Merchants.STATUS_OK), false);
		if (saveMerchants != null) {
			systemUser.setMerchantsId(saveMerchants.getId());
			mWX.setMerchantsId(saveMerchants.getId());
			mAli.setMerchantsId(saveMerchants.getId());
			role.setMerchantsId(saveMerchants.getId());
			role.setMerchantsName(saveMerchants.getName());
		}
		//保存角色
		boolean save1 = roleService.save(role);
		if (!save1) {
			throw new RollbackException("创建商户失败");
		}
		//保存用户
		boolean sysUser = userService.save(systemUser);
		if (!sysUser) {
			throw new RollbackException("创建商户失败");
		}
		//保存用户角色
		UserRole userRole = new UserRole();
		userRole.setRoleId(role.getId());
		userRole.setUserId(systemUser.getId());
		userRole.setCreateTime(new Date());
		userRole.setUpdateTime(new Date());
		userRole.setCreateUser(userId);

		Role saveRole = roleService.getOne(new LambdaQueryWrapper<Role>()
				.eq(Role::getName, role.getName())
				.eq(Role::getStatus, Role.STATUS_OK), false);
		if (Optional.ofNullable(saveRole).isPresent()) {
			userRole.setRoleId(saveRole.getId());
		}
		//保存用户和角色关系
		Map<String, Object> smsMsg = SmsMsgUtil.getSmsMsg(SmsCodeTypeConstants.ADD_MERCHANTS, systemUser.getName(), systemUser.getLoginName(), pwd);
		boolean b = remoteSmsService.sendSms(systemUser.getPhone(), SmsCodeTypeConstants.ADD_MERCHANTS, smsMsg,
				SmsCodeTypeConstants.SYSTEM_USER_TYPE, systemUser.getLoginName());
		if (!b) {
			throw new RollbackException("短信发送失败，请稍后再试");
		}
		return Response.success("操作成功");
	}

	@Override
	@Transactional
	public Response edit(MerchantsVo vo) {
		int count = (int) this.count(new LambdaQueryWrapper<Merchants>()
				.eq(Merchants::getName, vo.getName())
				.ne(Merchants::getStatus, Merchants.STATUS_DEL)
				.ne(Merchants::getId, vo.getId()));
		if (count > 0) {
			return Response.error("商户名称:" + vo.getName() + "已存在");
		}
		//如果账户不为空则校验账户是否已存在
		if (StringUtils.isNotEmpty(vo.getAccount())) {
			int accountCount = (int) userService.count(new LambdaQueryWrapper<SystemUser>()
					.eq(SystemUser::getLoginName, vo.getAccount())
					.eq(SystemUser::getStatus, SystemUser.STATUS_OK)
					.ne(SystemUser::getId, vo.getSystemUserId()));
			if (accountCount > 0) {
				return Response.error("该账号已存在！");
			}
		}
		//补充数据
		Merchants merchants = new Merchants();
		BeanUtils.copyProperties(vo, merchants);
		merchants.setUpdateTime(new Date());
		//商户类型根据判断修改
		if (Optional.ofNullable(vo.getAccountType()).isPresent()) {
			merchants.setMerchantsType(vo.getAccountType());
		}
		boolean b = this.updateById(merchants);
		if (!b) {
			throw new RollbackException("修改商户失败");
		}
		SystemUser systemUser = userService.getById(vo.getSystemUserId());
		if (Optional.ofNullable(systemUser).isPresent()) {
//            if (StringUtils.isNotEmpty(vo.getPass())) {
//                systemUser.setLogin_password(md5PasswordEncoder.encode(vo.getPass()));
//            }
			if (StringUtils.isNotEmpty(vo.getAccount())) {
				systemUser.setLoginName(vo.getAccount());
			}
			if (StringUtils.isNotEmpty(vo.getPhone())) {
				systemUser.setPhone(vo.getPhone());
			}
			if (Optional.ofNullable(vo.getAccountType()).isPresent()) {
				systemUser.setMerchantsAccountType(vo.getAccountType());
			}
			boolean b1 = userService.updateById(systemUser);
			if (!b1) {
				throw new RollbackException("修改商户失败");
			}
		}
		return Response.success("操作成功");
	}

}

