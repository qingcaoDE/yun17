package com.hw.common.core.constants;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * 文件常量
 *
 * @author dingshijun
 * @date 2022-06-22
 **/
public class FileConstants {

	//oss超管模块文件存放目录
	public static final String SUPER_FILE = "hw/super/file";

	/**
	 * 内容类型 视频
	 */
	public static final String CONTENT_TYPE_VIDEO = "video";

	/**
	 * 内容类型 图片
	 */
	public static final String CONTENT_TYPE_IMAGE = "image";

	/**
	 * 内容类型 文档应用
	 */
	public static final String CONTENT_TYPE_APPLICATION = "application";

	/**
	 * 图片后缀集群
	 */
	public static final List<String> PICTURE = new ArrayList<>();

	/**
	 * 视频后缀群
	 */
	public static final List<String> VIDEO = new ArrayList<>();

	/**
	 * 文档后缀集群
	 */
	public static final List<String> DOCUMENT = new ArrayList<>();

	/**
	 * 最大图片文件大小 单位 M
	 */
	public static final Integer MAX_PICTURE_SIZE = 2;

	/**
	 * 最大视频文件大小 单位 M
	 */
	public static final Integer MAX_VIDEO_SIZE = 20;

	/**
	 * 最大文档文件大小 单位 M
	 */
	public static final Integer MAX_DOCUMENT_SIZE = 100;

	static {
		PICTURE.add("gif");
		PICTURE.add("png");
		PICTURE.add("jpg");
		PICTURE.add("jpng");
		PICTURE.add("jpeg");
		PICTURE.add("GIF");
		PICTURE.add("PNG");
		PICTURE.add("JPG");
		PICTURE.add("JPNG");
		PICTURE.add("JPEG");

		VIDEO.add("mp4");

		DOCUMENT.add("doc");
		DOCUMENT.add("docx");
		DOCUMENT.add("xlsx");
		DOCUMENT.add("xls");
		DOCUMENT.add("ppt");
		DOCUMENT.add("pptx");
		DOCUMENT.add("pdf");
	}

	public static String check(MultipartFile file) {
		return check(file,
				MAX_VIDEO_SIZE,
				MAX_PICTURE_SIZE,
				MAX_DOCUMENT_SIZE);
	}

	/**
	 * @Description 文件检查
	 * @Date 2023/12/4 11:30
	 * @param file 文件
	 * @param maxVideoSize 最大视频文件大小 单位 M
	 * @param maxPictureSize 最大图片文件大小 单位 M
	 * @param maxDocumentSize 最大视频文件大小 单位 M
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public static String check(MultipartFile file,
	                           Integer maxVideoSize,
	                           Integer maxPictureSize,
	                           Integer maxDocumentSize) {
		String contentType = file.getContentType();
		if (StringUtils.isBlank(contentType)) {
			return "上传文件类型无法识别";
		}
		//后缀名
		String suffixName = FileUtil.extName(file.getOriginalFilename());
		//视频
		if (contentType.startsWith(CONTENT_TYPE_VIDEO)) {
			if (!VIDEO.contains(suffixName)) {
				return getFormatMsg(VIDEO);
			}
			if (restrictFileSize(file, maxVideoSize)) {
				return getSizeMsg(maxVideoSize);
			}
		}
		//图片
		else if (contentType.startsWith(CONTENT_TYPE_IMAGE)) {
			if (!PICTURE.contains(suffixName)) {
				return getFormatMsg(PICTURE);
			}
			if (restrictFileSize(file, maxPictureSize)) {
				return getSizeMsg(maxPictureSize);
			}
		}
		//文档应用
		else if (contentType.startsWith(CONTENT_TYPE_APPLICATION)) {
			if (!DOCUMENT.contains(suffixName)) {
				return getFormatMsg(DOCUMENT);
			}
			if (restrictFileSize(file, maxDocumentSize)) {
				return getSizeMsg(maxDocumentSize);
			}
		} else {
			return "未加入的识别类型" + contentType;
		}
		return null;
	}

	/**
	 * 返回格式消息
	 * @param types
	 * @return
	 */
	private static String getFormatMsg(List<String> types) {
		return "文件格式不正确，请上传" + types + "格式文件";
	}

	/**
	 * 返回限制文件大小消息
	 * @param size
	 * @return
	 */
	private static String getSizeMsg(Integer size) {
		return "文件过大,请上传小于" + size + "M的文件";
	}

	/**
	 * 判断文件的大小 大于限制大小时返回true
	 * @param file 文件
	 * @param maxSize 文件最大size 单位为M
	 * @return
	 */
	public static boolean restrictFileSize(MultipartFile file, double maxSize) {
		long len = file.getSize();
		double fileSize = (double) len / 1048576;
		return fileSize > maxSize;
	}

	/**
	 * @Description 生成OSS上传路径
	 * @Date 2023/12/18 11:28
	 * @param fileCatalogue 文件目录
	 * @param suffix 后缀
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public static String fileUrl(String fileCatalogue, String suffix) {
		// 格式 yyyy-MM-dd
		String[] split = DateUtil.today().split("-");
		String path = split[0] + "/" + split[1] + "/" + split[2];
		String key = fileCatalogue.concat("/").concat(path).concat("/").concat(IdUtil.objectId()).concat(".").concat(suffix);
		return key;
	}

}
