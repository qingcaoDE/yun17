package com.hw.system.service.common;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.OssFile;

public interface IOssFileService extends IService<OssFile> {

    void createOssFile(OssFile ossFile);

    OssFile getOssFileByPk(Long filePk);

}
