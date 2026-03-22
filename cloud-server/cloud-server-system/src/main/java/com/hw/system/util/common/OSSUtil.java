package com.hw.system.util.common;

import com.aliyun.oss.*;
import com.aliyun.oss.model.Bucket;
import com.aliyun.oss.model.OSSObject;
import com.hw.common.core.constants.FileConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;

/**
 * @Description 阿里云OSS存储对象上传图片工具类
 * @PackageName com.hw.system.util.common
 * @Classname OSSClientUtil
 * @Author hewen
 * @Date 2024/1/16 14:10
 */
@Slf4j
@Configuration
public class OSSUtil {

	/** 阿里云API的密钥Access Key ID */
	private static String accessKeyId;

	/** 阿里云API的密钥Access Key Secret */
	private static String accessKeySecret;

	/** 阿里云API的内或外网域名 */
	private static String endpoint;

	/** 阿里云API的bucket名称 */
	private static String bucketName;

	/**
	 * 原始路径
	 */
	private static String accessUrl;

	private static String rolearn;

	public static String upload(String fileCatalogue, String suffix, String url) {
		try {
			URL u = new URL(url);
			InputStream inputStream = u.openStream();
			return upload(fileCatalogue, suffix, inputStream, true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static String upload(String fileCatalogue, String suffix, InputStream in) {
		return upload(fileCatalogue, suffix, in, true);
	}

	/**
	 * 上传文件
	 * @param fileCatalogue 业务路径
	 * @param in
	 * @return
	 */
	public static String upload(String fileCatalogue, String suffix, InputStream in, boolean isConcat) {
		String key = FileConstants.fileUrl(fileCatalogue, suffix);
		OSS oss = getOSSClient();
		try {
			oss.putObject(bucketName, key, in);
			log.info("上传文件成功，文件路径：{}", httpUrl(key));
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			oss.shutdown();
		}
		return isConcat ? httpUrl(key) : key;
	}

	/**
	 * 生成Http访问整体路径
	 *
	 * @param key
	 * @return
	 */
	private static String httpUrl(String key) {
		return accessUrl.concat(key);
	}

	/**
	 * 创建存储空间
	 * @param ossClient OSS连接
	 * @param bucketName 存储空间
	 * @return
	 */
	public static String createBucketName(OSSClient ossClient, String bucketName) {
		// 存储空间
		if (!ossClient.doesBucketExist(bucketName)) {
			// 创建存储空间
			Bucket bucket = ossClient.createBucket(bucketName);
			log.info("创建存储空间成功");
			return bucket.getName();
		}
		return bucketName;
	}

	/**
	 * 删除存储空间buckName
	 * @param ossClient oss对象
	 * @param bucketName 存储空间
	 */
	public static void deleteBucket(OSSClient ossClient, String bucketName) {
		ossClient.deleteBucket(bucketName);
		log.info("删除" + bucketName + "Bucket成功");
	}

	/**
	 * 创建模拟文件夹
	 * @param ossClient oss连接
	 * @param bucketName 存储空间
	 * @param folder 模拟文件夹名如"qj_nanjing/"
	 * @return 文件夹名
	 */
	public static String createFolder(OSSClient ossClient, String bucketName, String folder) {
		// 判断文件夹是否存在，不存在则创建
		if (!ossClient.doesObjectExist(bucketName, folder)) {
			// 创建文件夹
			ossClient.putObject(bucketName, folder, new ByteArrayInputStream(new byte[0]));
			log.info("创建文件夹成功");
			// 得到文件夹名
			OSSObject object = ossClient.getObject(bucketName, folder);
			return object.getKey();
		}
		return folder;
	}

	/**
	 * 根据key删除OSS服务器上的文件
	 * @param ossClient oss连接
	 * @param bucketName 存储空间
	 * @param folder 模拟文件夹名 如"qj_nanjing/"
	 * @param key Bucket下的文件的路径名+文件名 如："upload/cake.jpg"
	 */
	public static void deleteFile(OSSClient ossClient, String bucketName, String folder, String key) {
		ossClient.deleteObject(bucketName, folder + key);
		log.info("删除" + bucketName + "下的文件" + folder + key + "成功");
	}

	@Value("${oss.config.accesskey:#{null}}")
	public void setAccessKeyId(String accessKeyId) {
		OSSUtil.accessKeyId = accessKeyId;
	}

	@Value("${oss.config.secret:#{null}}")
	public void setAccessKeySecret(String accessKeySecret) {
		OSSUtil.accessKeySecret = accessKeySecret;
	}

	@Value("${oss.config.ossEndpoint:#{null}}")
	public void setEndpoint(String endpoint) {
		OSSUtil.endpoint = endpoint;
	}

	@Value("${oss.config.bucket:#{null}}")
	public void setBucketName(String bucketName) {
		OSSUtil.bucketName = bucketName;
	}

	@Value("${oss.config.accessUrl:#{null}}")
	public void setAccessUrl(String accessUrl) {
		OSSUtil.accessUrl = accessUrl;
	}

	@Value("${oss.config.rolearn:#{null}}")
	public void setRolearn(String rolearn) {
		OSSUtil.rolearn = rolearn;
	}

	/**
	 * 获取阿里云OSS客户端对象
	 * @return ossClient
	 */
	public static OSS getOSSClient() {
		return new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
	}

}
