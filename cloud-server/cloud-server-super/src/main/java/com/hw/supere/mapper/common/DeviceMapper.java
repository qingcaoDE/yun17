package com.hw.supere.mapper.common;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.req.device.DeviceListReq;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.vo.device.DeviceVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface DeviceMapper extends BaseMapper<Device> {

    //查询数据分页列表
    IPage<DeviceVo> getList(Page<DeviceVo> page,
                            @Param("req") DeviceListReq req,
                            @Param("merchants") List<Long> merchants);

}

