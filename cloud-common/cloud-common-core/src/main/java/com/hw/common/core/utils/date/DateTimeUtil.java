package com.hw.common.core.utils.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * @author Administrator
 * @version 1.0.0
 * @ProjectName DateTimeUtil
 * @Description 时间工具类
 * @createTime 2021/4/3 0003 19:51
 */
public class DateTimeUtil {

	public static String getDateTimeStr() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date currTime = new Date();
		String curTime = formatter.format(currTime);
		return curTime;
	}

	public static String getDateTimeStr(Date date) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");    //格式化规则
		String strDate = sdf.format(date); //格式化成yyyy-MM-dd格式的时间字符串
		Date newDate = sdf.parse(strDate);
		return sdf.format(newDate);
	}

	public static Date getDateTime() throws ParseException {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date currTime = new Date();
		Date curTime = formatter.parse(formatter.format(currTime));
		return curTime;
	}

	public static String getDate() {
		return LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
	}

	/**
	 * @Description: getDatePoor 计算两个时间差
	 * @Param: [endDate, nowDate]
	 * @return: java.lang.String
	 * @Author: anxingtao
	 * @Date: 2020-10-2 21:28
	 */
	public static String getDatePoor(Date startDate, Date endDate) {
		long nd = 1000 * 24 * 60 * 60;
		long nh = 1000 * 60 * 60;
		long nm = 1000 * 60;
		// long ns = 1000;
		// 获得两个时间的毫秒时间差异
		long diff = endDate.getTime() - startDate.getTime();
		// 计算差多少天
		long day = diff / nd;
		// 计算差多少小时
		long hour = diff % nd / nh;
		// 计算差多少分钟
		long min = diff % nd % nh / nm;
		// 计算差多少秒//输出结果
		// long sec = diff % nd % nh % nm / ns;
		return day + "天" + hour + "小时" + min + "分钟";
	}

}
