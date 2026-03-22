package com.hw.system.service.common.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.system.mapper.common.UploadMapper;
import com.hw.system.service.common.IUploadService;
import com.hw.common.core.entity.common.UploadFile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @ProjectName UploadServiceImpl
 * @author bicycle
 * @version 1.0.0
 * @Description 
 * @createTime 2021/4/3 0003 20:29
 */
@Service
@Transactional(propagation = Propagation.SUPPORTS, readOnly = true, rollbackFor = Exception.class)
public class UploadServiceImpl extends ServiceImpl<UploadMapper, UploadFile> implements IUploadService {


}