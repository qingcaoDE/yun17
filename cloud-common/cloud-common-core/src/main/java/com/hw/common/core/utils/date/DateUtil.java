package com.hw.common.core.utils.date;

import com.hw.common.core.exception.MyException;
import com.hw.common.core.utils.datahandle.QueryRequest;
import org.apache.commons.lang3.StringUtils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * @author Administrator
 * @version 1.0.0
 * @ProjectName DateUtil
 * @Description 日期时间工具类
 * @createTime 2021/4/3 0003 19:52
 */
public class DateUtil {

    public static final String FULL_TIME_PATTERN = "yyyyMMddHHmmss";

    public static final String FULL_TIME_SPLIT_PATTERN = "yyyy-MM-dd HH:mm:ss";

    public static final String DATE_SPLIT_PATTERN = "yyyy-MM-dd";

    public static final String CST_TIME_PATTERN = "EEE MMM dd HH:mm:ss zzz yyyy";

    public static String formatFullTime(LocalDateTime localDateTime) {
        return formatFullTime(localDateTime, FULL_TIME_PATTERN);
    }

    public static String formatFullTime(LocalDateTime localDateTime, String pattern) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(pattern);
        return localDateTime.format(dateTimeFormatter);
    }

    public static String getDateFormat(Date date, String dateFormatType) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormatType, Locale.CHINA);
        return simpleDateFormat.format(date);
    }

    public static String formatCSTTime(String date, String format) throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CST_TIME_PATTERN, Locale.US);
        Date usDate = simpleDateFormat.parse(date);
        return DateUtil.getDateFormat(usDate, format);
    }

    public static String formatInstant(Instant instant, String format) {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        return localDateTime.format(DateTimeFormatter.ofPattern(format));
    }

    public static int daysBetween24(Date date1, Date date2) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date1);
        long time1 = cal.getTimeInMillis();
        cal.setTime(date2);
        long time2 = cal.getTimeInMillis();
        long between_days = (time2 - time1) / (1000 * 3600 * 24);
        return Integer.parseInt(String.valueOf(between_days));
    }

    public static int daysBetween(Date date1, Date date2) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            Date vdate1 = new SimpleDateFormat("yyyy-MM-dd").parse(formatter.format(date1));
            Date vdate2 = new SimpleDateFormat("yyyy-MM-dd").parse(formatter.format(date2));
            return daysBetween24(vdate1, vdate2);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static Date addDays(Date date, int days) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            Date vdate1 = new SimpleDateFormat("yyyy-MM-dd").parse(formatter.format(DateUtils.addDay(date, days)));
            return vdate1;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static Date f(Date date, int days) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            Date vdate1 = new SimpleDateFormat("yyyy-MM-dd").parse(formatter.format(DateUtils.addDay(date, days)));
            return vdate1;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static int minuteBetween(Date date1, Date date2) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date1);
        long time1 = cal.getTimeInMillis();
        cal.setTime(date2);
        long time2 = cal.getTimeInMillis();
        long between = (time2 - time1) / (1000 * 60);
        return Integer.parseInt(String.valueOf(between));
    }

    /**
     * date2比date1多的天数
     *
     * @param startDate
     * @param endDate
     * @return
     */
    public static int differentDays(Date startDate, Date endDate) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(startDate);

        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(endDate);
        int day1 = cal1.get(Calendar.DAY_OF_YEAR);
        int day2 = cal2.get(Calendar.DAY_OF_YEAR);

        int year1 = cal1.get(Calendar.YEAR);
        int year2 = cal2.get(Calendar.YEAR);
        if (year1 != year2) {//同一年
            int timeDistance = 0;
            for (int i = year1; i < year2; i++) {
                if (i % 4 == 0 && i % 100 != 0 || i % 400 == 0)    //闰年
                {
                    timeDistance += 366;
                } else    //不是闰年
                {
                    timeDistance += 365;
                }
            }

            return timeDistance + (day2 - day1);
        } else {// 不同年
            return day2 - day1;
        }
    }


    /**
     * 处理传入数据的开始结束时间
     * @param
     * @return
     */
    public static void setStartAndEndTime(QueryRequest queryRequest) {
        Object startTime = queryRequest.getParam("startTime");
        Object endTime = queryRequest.getParam("endTime");
        if (Optional.ofNullable(startTime).isPresent() && Optional.ofNullable(endTime).isPresent()
                && StringUtils.isNotEmpty(startTime.toString()) && StringUtils.isNotEmpty(endTime.toString())) {
            queryRequest.addParam("startTime", getStartTime(startTime.toString()));
            queryRequest.addParam("endTime", getEndTime(endTime.toString()));
        }
    }

    public static Map<String, String> handleStartAndEnd(String start, String end) throws MyException {
        Map<String, String> map = new HashMap<>();
        if (StringUtils.isBlank(start) && StringUtils.isBlank(end)) {
            return map;
        }
        if (StringUtils.isBlank(start)) {
            start = end;
        }
        if (StringUtils.isBlank(end)) {
            end = start;
        }
        // 校验时间格式
        DateFormat df = new SimpleDateFormat(DATE_SPLIT_PATTERN);
        df.setLenient(false);//表示严格验证
        if (StringUtils.isNotBlank(start) && StringUtils.isNotBlank(end)) {
            try {
                Date startTime = df.parse(start);
                Date endTime = df.parse(end);
                if (startTime.getTime() > endTime.getTime()) {
                    throw new MyException("开始时间不能小于结束时间");
                }
            } catch (ParseException e) {
                throw new MyException("时间格式错误");
            }
        }
        start = getStartTime(start);
        end = getEndTime(end);
        map.put("start", start);
        map.put("end", end);
        return map;
    }

    /**
     * 开始时间
     * @param str
     * @return
     */
    public static String getStartTime(String str) {
        if (StringUtils.isNotBlank(str)) {
            return str + " 00:00:00";
        } else {
            return null;
        }
    }

    /**
     * 结束时间
     * @param str
     * @return
     */
    public static String getEndTime(String str) {
        if (StringUtils.isNotBlank(str)) {
            return str + " 23:59:59";
        } else {
            return null;
        }
    }

    public static void main(String[] args) {
        try {
            Date startDate = org.apache.commons.lang3.time.DateUtils.parseDateStrictly("2012-02-01", "yyyy-MM-dd");
            System.out.println(getDateFormat(startDate, "yyyy-MM-dd"));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }

}
