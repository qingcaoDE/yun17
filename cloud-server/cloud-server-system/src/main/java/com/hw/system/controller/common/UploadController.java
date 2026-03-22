package com.hw.system.controller.common;

import cn.hutool.core.lang.UUID;
import com.hw.common.core.entity.common.UploadFile;
import com.hw.common.core.exception.MyException;
import com.hw.common.core.utils.bean.SecurityUtils;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.datahandle.PageData;
import com.hw.common.core.utils.date.DateTimeUtil;
import com.hw.common.core.utils.upload.FileUtil;
import com.hw.common.core.utils.upload.ParaUtil;
import com.hw.system.service.common.IUploadService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @ProjectName UploadController
 * @author bicycle
 * @version 1.0.0
 * @Description 附件上传
 * @createTime 2021/4/3 0003 20:27
 */
@Slf4j
@Validated
@RestController
@RequestMapping("upload")
public class UploadController{

    @Autowired
    public IUploadService uploadService;


    //=======================================================file 处理================================================

    /**
     * @title uploadFile
     * @description 上传附件
     * @author bicycle
     * @updateTime 2021/4/3 0003 20:27
     */
    @ResponseBody
    @PostMapping("uploadFile")
    public Response uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        UploadFile uploadFile = new UploadFile();
        System.out.println(file);
        if (null != file) {
            String myFileName = file.getOriginalFilename();// 文件原名称
            String fileSuffix = myFileName.substring(myFileName.lastIndexOf("."));//文件类型
            String fileType = myFileName.substring(myFileName.lastIndexOf(".")+1);//文件后缀
            //保存文件
            String savePath = ParaUtil.localName;
            String path = ParaUtil.common+ DateTimeUtil.getDate()+"/"+ UUID.fastUUID()+fileSuffix;
            File files = new File(savePath+path);
            if (!files.getParentFile().exists()){
                files.getParentFile().mkdirs();
            }
            try {
                file.transferTo(files);
                uploadFile.setId(UUID.fastUUID().toString());
                uploadFile.setName(myFileName);
                uploadFile.setDesnames(myFileName);
                uploadFile.setFilePath(path);
                uploadFile.setFileType(fileType);
                uploadFile.setFileSize(files.length()+"");
                uploadFile.setFileSuffix(fileSuffix);

                String time = DateTimeUtil.getDateTimeStr();
                uploadFile.setCreateTime(time);
                //处理数据权限
                String userId = SecurityUtils.getUserIdToString();
                uploadFile.setCreateUser(userId);
//                uploadFile.setCreate_organize(organize_id);
                uploadService.save(uploadFile);
                uploadFile.setShowFilePath(ParaUtil.cloudfile+path);
            } catch (IOException e) {
                return new Response().failMessage("上传失败");
            }
        }else{
            return new Response().failMessage("文件为空");
        }
        return new Response().successMessage("上传成功");
    }

    /**
     * @title delFile
     * @description 删除附件
     * @author bicycle
     * @updateTime 2021/4/3 0003 20:27
     */
    @GetMapping("/delFile")
    public void delFile(@RequestParam String id, @RequestParam String file_path) throws MyException {
        Map<String, Object> json = new HashMap<>();
        try {
            //查询信息
            File pathFile = new File(ParaUtil.localName + file_path);
            pathFile.delete();
            pathFile.deleteOnExit();
            //删除数据
            uploadService.removeById(id);
            json.put("success",true);
            json.put("mes","删除信息成功");
        } catch (Exception e) {
            String message = "删除信息失败";
            json.put("success",false);
            json.put("mes","删除信息失败");
            log.error(message, e);
            throw new MyException(message);
        }
    }

    /**
     * @title downloadFile
     * @description 下载附件
     * @author bicycle
     * @updateTime 2021/4/3 0003 20:28
     */
    @GetMapping("/downloadFile")
    public void downloadFile(@RequestParam String file_path, @RequestParam String name,HttpServletResponse response) throws Exception {
        FileUtil.downFile(response,ParaUtil.localName+file_path,name);
    }



    //==========================================以下内容暂未用到==============================================================




    /**
     * @title uploadOnlyLocalFile
     * @description 上传本地不存储
     * @author bicycle
     * @updateTime 2021/4/3 0003 20:28
     */
    @RequestMapping(value = "/uploadOnlyLocalFile", method = RequestMethod.POST)
    public Response uploadOnlyLocalFile(HttpServletRequest request, MultipartFile file) throws Exception {
        PageData pd = new PageData(request);
        String filename = file.getOriginalFilename();// 文件原名称
        String fileSuffix = filename.substring(filename.lastIndexOf("."));//文件类型
        String fileType = filename.substring(filename.lastIndexOf(".")+1);//文件后缀

        //保存文件
        String savePath = ParaUtil.localName;
        String path = ParaUtil.common+DateTimeUtil.getDate()+"/"+ UUID.fastUUID()+fileSuffix;
        File files = new File(savePath+path);
        if (!files.getParentFile().exists()){
            files.getParentFile().mkdirs();
        }
        file.transferTo(files);
        pd.put("name",filename);
        pd.put("desnames",filename);
        pd.put("file_path",path);
        pd.put("file_type",fileType);
        pd.put("file_size",files.length());
        pd.put("show_path",ParaUtil.cloudfile+path);
        return new Response().successData(pd);
    }

    /**
     * @title delOnlyLocalFile
     * @description 删除本地附件
     * @author bicycle
     * @updateTime 2021/4/3 0003 20:28
     */
    @RequestMapping(value = "/delOnlyLocalFile", method = RequestMethod.GET)
    public Response delOnlyLocalFile(HttpServletRequest request) throws Exception {
        PageData pd = new PageData(request);

        String savePath = ParaUtil.localName;
        File files = new File(savePath+pd.get("file_path"));
        files.delete();
        files.deleteOnExit();
        return new Response().successMessage("文件删除成功");
    }


    /** 
     * @Description: downloadFile 
     * @Param: [request, response, session] 
     * @return: void 
     * @author: bicycle
     * @Date: 2019-3-11 11:05 
     */ 
//    @RequestMapping(value = "/downloadFile", method = RequestMethod.GET)
//    public void downloadFile(HttpServletRequest request, HttpServletResponse response , HttpSession session) throws Exception {
//        PageData pd = new PageData(request);
////        String savePath = ParaUtil.xmAddress;
//        String savePath= request.getSession().getServletContext().getRealPath("/");
//        System.out.println("##################:"+savePath+pd.get("file_path").toString());
//        FileUtil.downFile(response,savePath+pd.get("file_path").toString(),pd.get("name").toString());
//    }



}
