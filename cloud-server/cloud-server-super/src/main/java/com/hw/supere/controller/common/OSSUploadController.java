package com.hw.supere.controller.common;

import cn.hutool.core.io.FileUtil;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.OSSObjectSummary;
import com.aliyun.oss.model.ObjectListing;
import com.hw.common.core.constants.FileConstants;
import com.hw.common.core.entity.common.OssFile;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.exception.MyException;
import com.hw.common.core.utils.bean.SecurityUtils;
import com.hw.common.core.web.entity.Response;
import com.hw.supere.properties.OssProperties;
import com.hw.supere.service.common.OssFileService;
import com.hw.supere.service.common.DeviceService;
import com.hw.supere.util.Base64DecodeMultipartFile;
import com.hw.supere.util.ZxingUtil;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.List;

/**
 * oss文件上传
 * @author dingshijun
 * @date 2022-06-22
 */
@RestController
@RequestMapping("ossUpload")
public class OSSUploadController {

	@Resource
	private OssProperties ossProperties;

	@Resource
	private OssFileService ossFileService;

	@Resource
	private DeviceService deviceService;

	/**
	 * @description 上传附件
	 * @title uploadFile
	 * @author bicycle
	 * @updateTime 2021/4/3 0003 20:27
	 */
	@PostMapping(value = "/uploadFile")
	public Response uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
		String check = FileConstants.check(file);
		if (check != null) {
			return Response.error(check);
		}
		//后缀名
		String suffixName = FileUtil.extName(file.getOriginalFilename());
		String url = upload(FileConstants.SUPER_FILE, suffixName, file.getBytes(), false);
		OssFile ossFile = new OssFile();
		ossFile.setOssUrl(ossProperties.getAccessUrl());
		ossFile.setOssPatch(url);
		ossFile.setUploadUserPk(SecurityUtils.getUserId());
		ossFile.setUploadTime(new Date());
		boolean save = ossFileService.save(ossFile);
		if (save) {
			return Response.success(ossFile);
		} else {
			return Response.error("上传文件失败");
		}
	}

	public static final String ZIXING_BASE_CONTENT = "https://www.hw.com?qr_code=";

	/**
	 * @description 车辆二维码生成
	 * @author bicycle
	 */
	@PostMapping("/genZxing")
	@Transactional(rollbackFor = Exception.class)
	public Response genZxing(@RequestBody Device device) throws MyException {
		if (device.getDevicePk() == null) {
			return Response.error("车辆主键不能为空");
		}
		Device oldDevice = deviceService.getById(device.getDevicePk());
		if (oldDevice == null) {
			return Response.error("车辆不存在");
		}
//      if (StringUtils.isNotEmpty(oldDevice.getQrUrl())) return new MyResponse().successData(oldDevice.getQrUrl());
		//生成base64的二维码
		//       String base64QRCode = QrCodeUtil.getBase64QRCode(BusinessConstants.ZIXING_BASE_CONTENT + oldDevice.getDeviceSn());
//      System.out.println(base64QRCode);
		String url = "";
		try {
			String base64QRCode = ZxingUtil.encodeStr(ZIXING_BASE_CONTENT + oldDevice.getDeviceSn(), oldDevice.getDeviceSn());
			//转换为二维码图片
			MultipartFile multipartFile = Base64DecodeMultipartFile.base64ToMultipart(base64QRCode);
			try {
				//获取stream格式文件
				InputStream inputStream = multipartFile.getInputStream();
				url = upload(FileConstants.SUPER_FILE, "png", inputStream, false);
			} catch (Exception e) {
				throw new MyException("转换错误");
			}
		} catch (Exception e) {
			throw new MyException("生成二位码出错");
		}
		oldDevice.setQrUrl(ossProperties.getAccessUrl() + url);
		oldDevice.setUpdateTime(new Date());
		boolean update = deviceService.updateById(oldDevice);
		if (!update) {
			return Response.error("修改失败");
		}
		OssFile ossFile = new OssFile();
		ossFile.setOssUrl(ossProperties.getAccessUrl());
		ossFile.setOssPatch(url);
		ossFile.setUploadUserPk(SecurityUtils.getUserId());
		ossFile.setUploadTime(new Date());
		boolean save = ossFileService.save(ossFile);
		if (save) {
			return new Response().successData(oldDevice.getQrUrl());
		} else {
			return Response.error("上传文件失败");
		}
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
	 * @param fileCatalogue 业务路径
	 * @param bytes    字节数组
	 * @return
	 */
	public String upload(String fileCatalogue, String suffix, byte[] bytes, boolean isConcat) {
		// 生成文件路径
		String key = FileConstants.fileUrl(fileCatalogue, suffix);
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
	 * @param fileCatalogue 业务路径
	 * @param in       输入流
	 * @return
	 */
	public String upload(String fileCatalogue, String suffix, InputStream in, boolean isConcat) {
		// 生成文件路径
		String key = FileConstants.fileUrl(fileCatalogue, suffix);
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
	 * @param fileCatalogue 业务路径
	 * @param file     文件
	 * @return
	 */
	public String upload(String fileCatalogue, String suffix, File file, boolean isConcat) {
		// 生成文件路径
		String key = FileConstants.fileUrl(fileCatalogue, suffix);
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
