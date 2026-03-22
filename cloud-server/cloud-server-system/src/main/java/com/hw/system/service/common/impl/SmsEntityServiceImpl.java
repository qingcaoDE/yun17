package com.hw.system.service.common.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.Sms;
import com.hw.system.mapper.common.SmsMapper;
import com.hw.system.service.common.ISmsEntityService;
import org.springframework.stereotype.Service;

@Service
public class SmsEntityServiceImpl extends ServiceImpl<SmsMapper, Sms> implements ISmsEntityService {

}
