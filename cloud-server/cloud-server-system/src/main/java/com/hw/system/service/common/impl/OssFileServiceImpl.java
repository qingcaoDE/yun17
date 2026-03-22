package com.hw.system.service.common.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.system.mapper.common.OssFileMapper;
import com.hw.system.service.common.IOssFileService;
import com.hw.common.core.entity.common.OssFile;
import org.springframework.stereotype.Service;

@Service
public class OssFileServiceImpl
        extends ServiceImpl<OssFileMapper, OssFile> implements
        IOssFileService {


    @Override
    public void createOssFile(OssFile ossFile) {
        save(ossFile);
    }

    @Override
    public OssFile getOssFileByPk(Long filePk) {
        return getById(filePk);
    }
}
