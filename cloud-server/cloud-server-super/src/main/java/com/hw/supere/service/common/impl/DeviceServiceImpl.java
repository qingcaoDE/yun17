package com.hw.supere.service.common.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.req.device.DeviceListReq;
import com.hw.common.core.utils.bean.SecurityUtils;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.utils.date.DateUtil;
import com.hw.common.core.vo.device.DeviceVo;
import com.hw.supere.mapper.common.DeviceMapper;
import com.hw.supere.properties.AliRocketProperties;
import com.hw.supere.service.common.DeviceService;
import com.hw.supere.service.common.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * @author caineng
 * @since 2022-05-23 16:45:16
 */
@Service
public class DeviceServiceImpl extends ServiceImpl<DeviceMapper, Device> implements DeviceService {

    @Resource
    private AliRocketProperties aliRocketProperties;

    @Resource
    private UserService userService;

    @Override
    public IPage<DeviceVo> getList(DeviceListReq req) {
        List<Long> merchants = userService.getAllMerchants(SecurityUtils.getUserId());
        req.setStartTime(DateUtil.getStartTime(req.getStartTime()));
        req.setEndTime(DateUtil.getEndTime(req.getEndTime()));
        req.setUpdateStartTime(DateUtil.getStartTime(req.getUpdateStartTime()));
        req.setUpdateEndTime(DateUtil.getEndTime(req.getUpdateEndTime()));
        Page<DeviceVo> page = QueryRequest.getPage(req);
        return this.baseMapper.getList(page, req, merchants);
    }


}

