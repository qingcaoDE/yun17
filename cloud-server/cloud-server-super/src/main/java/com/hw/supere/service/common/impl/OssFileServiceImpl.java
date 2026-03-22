package com.hw.supere.service.common.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.OssFile;
import com.hw.supere.mapper.common.OssFileMapper;
import com.hw.supere.service.common.OssFileService;
import org.springframework.stereotype.Service;

@Service
public class OssFileServiceImpl
		extends ServiceImpl<OssFileMapper, OssFile> implements
		OssFileService {

}
