package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("t_oss_file")
public class OssFile {

    /**
     * 文件id
     */
    @TableId(value = "file_pk", type = IdType.AUTO)
    private Long filePk;

    /**
     * 相对路径
     */
    @TableField(value = "oss_patch")
    private String ossPatch;

    /**
     * 全量路径
     */
    @TableField(value = "oss_url")
    private String ossUrl;

    /**
     * 用户id
     */
    @TableField(value = "user_pk")
    private Long userPk;

    /**
     * 文件类型
     */
    @TableField(value = "file_type")
    private Integer fileType;

    /**
     * 上传用户id
     */
    @TableField(value = "upload_user_pk")
    private Long uploadUserPk;

    /**
     * 上传时间
     */
    @TableField(value = "upload_time")
    private Date uploadTime;


}
