package com.hw.system.task.tencent.im;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ZipUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.hw.system.configure.tencent.im.TencentCloudImService;
import com.hw.common.core.entity.common.CustomerServiceChat;
import com.hw.system.service.common.CustomerServiceChatService;
import com.hw.system.util.common.OSSUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.io.InputStream;
import java.net.URL;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @Description 腾讯云im定时任务
 * @PackageName com.hw.system.task.tencent.im
 * @Classname TencentCloudImTask
 * @Author hewen
 * @Date 2023/12/21 14:05
 */
@Slf4j
@Component
public class TencentCloudImTask {

	/**
	 * 文件母路径
	 */
	public static final String FILE = "hw/tencent/im";

	/**
	 * 音频路径
	 */
	public static final String FILE_SOUND = FILE + "/sound";

	/**
	 * 图片路径
	 */
	public static final String FILE_IMAGE = FILE + "/image";

	/**
	 * 文件路径
	 */
	public static final String FILE_FILE = FILE + "/file";

	/**
	 * 视频路径
	 */
	public static final String FILE_VIDEO = FILE + "/video";

	public static final String hwKEFU = "hwkefu";

	@Resource
	private TencentCloudImService tencentCloudImService;

	@Resource
	private CustomerServiceChatService customerServiceChatService;

	/**
	 * 存储历史消息
	 * 每次整点50分钟后执行一次
	 */
	@Scheduled(cron = "0 50 * * * ?")
	@SchedulerLock(name = "tencentCloudImSaveHistory", lockAtLeastFor = "30", lockAtMostFor = "120")
	public void tencentCloudImSaveHistory() {
		DateTime dateTime = DateUtil.offsetHour(new Date(), -1);
		String dataString = DateUtil.format(dateTime, "yyyyMMddHH");
//		JSONObject history = getHistory("2024011617");
		JSONObject history = getHistory(dataString);
		if (!history.containsKey("data")) {
			return;
		}
		JSONArray msgList = history.getJSONObject("data").getJSONArray("MsgList");
		if (msgList != null) {
			List<CustomerServiceChat> chatList = msgList.toJavaList(CustomerServiceChat.class);
			//账号集合
			Set<String> account = new HashSet<>();
			for (CustomerServiceChat chat : chatList) {
				chat.setCreateTime(DateUtil.date(Long.parseLong(chat.getMsgTimestamp() + "000")));
				String msgBody = chat.getMsgBody();
				chat.setMsgType(JSONArray.parse(msgBody).getJSONObject(0).getString("MsgType"));
				if (!chat.getFromAccount().equals(hwKEFU)) {
					account.add(chat.getFromAccount());
					chat.setUserAccount(chat.getFromAccount());
				} else {
					account.add(chat.getToAccount());
					chat.setUserAccount(chat.getToAccount());
				}
			}
			String userInfoList = tencentCloudImService.portraitGet(account);
			JSONObject json = JSONObject.parseObject(userInfoList);
			JSONArray userProfileItem = json.getJSONArray("UserProfileItem");
			for (CustomerServiceChat chat : chatList) {
				for (int i = 0; i < userProfileItem.size(); i++) {
					JSONObject jsonObject = userProfileItem.getJSONObject(i);
					if (!jsonObject.containsKey("ProfileItem")) {
						continue;
					}
					String toAccount = jsonObject.getString("To_Account");
					if (toAccount.equals(chat.getFromAccount()) || toAccount.equals(chat.getToAccount())) {
						JSONObject item = jsonObject.getJSONArray("ProfileItem").getJSONObject(0);
						chat.setUserName(item.getString("Value"));
					}
				}
				StoringInformation(chat);
			}
			customerServiceChatService.saveBatch(chatList);
		}
	}

	/**
	 * @Description 存储资源信息 修改资源地址
	 * @Date 2024/1/16 15:12
	 * @param chat
	 * @Return void
	 * @Throws
	 * @Author hewen
	 */
	private void StoringInformation(CustomerServiceChat chat) {
		switch (chat.getMsgType()) {
			//语音消息
			case CustomerServiceChat.TIMSoundElem -> {
				JSONArray parse = JSONArray.parse(chat.getMsgBody());
				JSONObject parsed = parse.getJSONObject(0);
				JSONObject msgContent = parsed.getJSONObject("MsgContent");
				String url = msgContent.getString("Url");
				if (!url.contains("audio")) {
					String path = OSSUtil.upload(FILE_SOUND, "mp3", url);
					msgContent.put("Url", path);
					chat.setMsgBody(parse.toJSONString());
				}
			}

			//图像消息
			case CustomerServiceChat.TIMImageElem -> {
				JSONArray parse = JSONArray.parse(chat.getMsgBody());
				JSONObject parsed = parse.getJSONObject(0);
				JSONObject msgContent = parsed.getJSONObject("MsgContent");
				JSONArray imageInfoArray = msgContent.getJSONArray("ImageInfoArray");
				for (int i = 0; i < imageInfoArray.size(); i++) {
					JSONObject object = imageInfoArray.getJSONObject(i);
					String url = object.getString("URL");
					String suffix;
					if (url.contains("images")) {
						suffix = "jpg";
					} else {
						if (url.contains("\\.[a-zA-Z0-9_]+\\?")) {
							suffix = url.substring(url.lastIndexOf(".") + 1);
						} else {
							suffix = "jpg";
						}
					}
					String path = OSSUtil.upload(FILE_IMAGE, suffix, url);
					object.put("URL", path);
				}
				chat.setMsgBody(parse.toJSONString());
			}

			//文件消息
			case CustomerServiceChat.TIMFileElem -> {
				JSONArray parse = JSONArray.parse(chat.getMsgBody());
				JSONObject parsed = parse.getJSONObject(0);
				JSONObject msgContent = parsed.getJSONObject("MsgContent");
				String url = msgContent.getString("Url");
				String fileName = msgContent.getString("FileName");
				String suffix = fileName.substring(fileName.lastIndexOf(".") + 1);
				String path = OSSUtil.upload(FILE_FILE, suffix, url);
				msgContent.put("Url", path);
				chat.setMsgBody(parse.toJSONString());
			}

			//视频消息
			case CustomerServiceChat.IMVideoFileElem -> {
				JSONArray parse = JSONArray.parse(chat.getMsgBody());
				JSONObject parsed = parse.getJSONObject(0);
				JSONObject msgContent = parsed.getJSONObject("MsgContent");
				String url = msgContent.getString("VideoUrl");
				String suffix = msgContent.getString("VideoFormat");
				String path = OSSUtil.upload(FILE_VIDEO, suffix, url);
				msgContent.put("VideoUrl", path);
				chat.setMsgBody(parse.toJSONString());
			}
		}
	}

	@SneakyThrows
	public JSONObject getHistory(String dataString) {
		JSONObject o = new JSONObject();
		String history = tencentCloudImService.getHistory(dataString);
		JSONObject j = JSONObject.parse(history);
		o.put("history", j);
		if (j.getString("ActionStatus").equals("OK")) {
			URL url = new URL(j.getJSONArray("File").getJSONObject(0).getString("URL"));
			InputStream inputStream = url.openStream();
			byte[] bytes = ZipUtil.unGzip(inputStream);
			String str = new String(bytes);
			o.put("data", JSONObject.parse(str));
		}
		return o;
	}

}
