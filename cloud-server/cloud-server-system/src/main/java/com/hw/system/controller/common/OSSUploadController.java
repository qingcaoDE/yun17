package com.hw.system.controller.common;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.OSSObjectSummary;
import com.aliyun.oss.model.ObjectListing;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hw.common.core.constants.FileConstants;
import com.hw.common.core.entity.common.OssFile;
import com.hw.common.core.utils.bean.SecurityUtils;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.utils.upload.FileTypeUtils;
import com.hw.system.properties.OssProperties;
import com.hw.system.service.common.IOssFileService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * oss文件上传
 *
 * @author dingshijun
 * @date 2022-06-22
 **/
@Slf4j
@RestController
@RequestMapping("ossUpload")
public class OSSUploadController{

	private static final Long VIDEO_MAX_SIZE = 20 * 1024 * 1024L;

	@Autowired
	private IOssFileService ossFileService;

	@Autowired
	private OssProperties ossProperties;

	@PostMapping("/upload")
	public Response upload(MultipartFile file) {
		if (file == null || file.getSize() == 0) {
			return Response.error("上传文件不能为空");
		}
		try {
			byte[] bytes = new byte[10];
			System.arraycopy(file.getBytes(), 0, bytes, 0, 10);
			String fileCode = FileTypeUtils.bytesToHexString(bytes).toLowerCase();
			String fileType = FileTypeUtils.getFileTypeForCode(fileCode);
			if (StringUtils.isBlank(fileType)) {
				return Response.error("当前格式文件暂不支持上传");
			}
			String contentType = file.getContentType();
			// 如果是视频文件
			if (StringUtils.isNotBlank(contentType) && contentType.startsWith("video")) {
				if (!fileType.equals("mp4")) {
					return Response.success("视频文件只支持mp4格式");
				}
				if (file.getSize() > VIDEO_MAX_SIZE) {
					return Response.error("视频不能超过20M");
				}
			} else {
				if (file.getSize() > VIDEO_MAX_SIZE / 10) {
					return Response.error("图片不能超过2M");
				}
			}
			log.info("upload file type : {}", fileType);
			String url = upload("upload", fileType, file.getInputStream(), false);
			OssFile ossFile = new OssFile();
			ossFile.setOssUrl(ossProperties.getAccessUrl());
			ossFile.setOssPatch(url);
			ossFile.setUploadUserPk(SecurityUtils.getUserId());
			ossFile.setUploadTime(new Date());
			ossFileService.createOssFile(ossFile);
			Map<String, String> map = new HashMap<>();
			map.put("url", ossProperties.getAccessUrl() + url);
			return Response.success(map);
		} catch (IOException e) {
			log.error("upload failed", e);
		}
		return Response.error("上传失败");
	}

	/**
	 * @param
	 * @return
	 */
	@GetMapping("/findOssFile")
	public Response findOssFile(HttpServletRequest request) {
		QueryRequest queryRequest = new QueryRequest(request);
		LambdaQueryWrapper<OssFile> ossFileLambdaQueryWrapper = new LambdaQueryWrapper<>();
		if (Optional.ofNullable(queryRequest.getParam("fileIds")).isPresent() && StringUtils.isNotEmpty(String.valueOf(queryRequest.getParam("fileIds")))) {
			List<String> fileIdList = Arrays.asList(String.valueOf(queryRequest.getParam("fileIds")).split(","));
			ossFileLambdaQueryWrapper.in(OssFile::getFilePk, fileIdList);
		}
		List<OssFile> ossFileList = ossFileService.list(ossFileLambdaQueryWrapper);
		ossFileList.forEach(ossFile -> {
			if (StringUtils.isEmpty(ossFile.getOssUrl())) {
				ossFile.setOssUrl(ossProperties.getAccessUrl());
			}
		});
		return new Response().successData(ossFileList);
	}

	/**
	 * OSS 客户端
	 *
	 * @return
	 */
	private OSS getInstance() {
		return new OSSClientBuilder().build(ossProperties.getOssEndpoint(), ossProperties.getAccesskey(), ossProperties.getSecret());
	}

	/**
	 * 上传文件
	 *
	 * @param business 业务路径
	 * @param bytes    字节数组
	 * @return
	 */
	public String upload(String business, String suffix, byte[] bytes, boolean isConcat) {
		// 生成文件路径
		String key = FileConstants.fileUrl(business, suffix);
		// 上传
		OSS oss = getInstance();
		oss.putObject(ossProperties.getBucket(), key, new ByteArrayInputStream(bytes));
		// 关闭连接
		oss.shutdown();
		// 返回结果
		return isConcat ? httpUrl(key) : key;
	}

	/**
	 * 上传文件
	 *
	 * @param business 业务路径
	 * @param in       输入流
	 * @return
	 */
	public String upload(String business, String suffix, InputStream in, boolean isConcat) {
		// 生成文件路径
		String key = FileConstants.fileUrl(business, suffix);
		// 上传
		OSS oss = getInstance();
		oss.putObject(ossProperties.getBucket(), key, in);
		// 关闭连接
		oss.shutdown();
		// 返回结果
		return isConcat ? httpUrl(key) : key;
	}

	/**
	 * 上传文件
	 *
	 * @param business 业务路径
	 * @param file     文件
	 * @return
	 */
	public String upload(String business, String suffix, File file, boolean isConcat) {
		// 生成文件路径
		String key = FileConstants.fileUrl(business, suffix);
		// 上传
		OSS oss = getInstance();
		oss.putObject(ossProperties.getBucket(), key, file);
		// 关闭连接
		oss.shutdown();
		// 返回结果
		return isConcat ? httpUrl(key) : key;
	}

	/**
	 * 删除OSS对象
	 *
	 * @param key 对象路径
	 */
	public void delete(String key) {
		getInstance().deleteObject(ossProperties.getBucket(), key);
	}

	/**
	 * 查询bucket下内容列表
	 *
	 * @return 内容列表
	 */
	public List<OSSObjectSummary> objects() {
		ObjectListing listing = getInstance().listObjects(ossProperties.getBucket());
		List<OSSObjectSummary> sums = listing.getObjectSummaries();
		return sums;
	}

	/**
	 * 生成Http访问整体路径
	 *
	 * @param key
	 * @return
	 */
	private String httpUrl(String key) {
		return ossProperties.getAccessUrl().concat(key);
	}

}
