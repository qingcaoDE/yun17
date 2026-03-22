package com.hw.system.mapper.common;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.entity.common.CustomerServiceChat;
import com.hw.system.req.system.CustomerServiceChatListReq;
import org.apache.ibatis.annotations.Param;

/**
 * @Description 客服聊天记录mapper
 * @PackageName com.hw.system.mapper.system
 * @Classname CustomerServiceChatMapper
 * @Author hewen
 * @Date 2023/12/21 17:17
 */
public interface CustomerServiceChatMapper extends BaseMapper<CustomerServiceChat> {

	IPage<CustomerServiceChat> getList(@Param("req") CustomerServiceChatListReq req, Page<CustomerServiceChat> page);

}
