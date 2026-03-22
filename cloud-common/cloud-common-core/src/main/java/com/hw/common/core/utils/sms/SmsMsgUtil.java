package com.hw.common.core.utils.sms;

import com.hw.common.core.constants.SmsCodeTypeConstants;
import com.hw.common.core.entity.common.Sms;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description (sms消息应用程序)
 * @PackageName com.hw.utils.sms
 * @Classname SmsMsgUtil
 * @Author hewen
 * @Date 2023/1/11 16:19
 */
public class SmsMsgUtil {

    public static Integer getMsgType(String templateId) {
        switch (templateId) {
            default:
                return Sms.MSG_TYPE_OTHER;
        }
    }

    @SafeVarargs
    public static <T> Map<String, Object> getSmsMsg(String templateId, T... obj) {
        Map<String, Object> parameter = new HashMap<>();
        switch (templateId) {
            case SmsCodeTypeConstants.RENT_WITHDRAWAL:
                parameter.put("number", obj[0]);
                parameter.put("money1", obj[1]);
                parameter.put("money2", obj[2]);
                parameter.put("address", obj[3]);
                break;
            case SmsCodeTypeConstants.OVER_DUE_ONE_NOTIFY:
            case SmsCodeTypeConstants.OVER_DUE_GT_ONE_NOTIFY:
                break;
            case SmsCodeTypeConstants.USING_VEHICLES:
                parameter.put("number", obj[0]);
                break;
            case SmsCodeTypeConstants.RETURN:
                parameter.put("money1", obj[0]);
                parameter.put("money2", obj[1]);
                parameter.put("money3", obj[2]);
                parameter.put("money4", obj[3]);
                break;
            case SmsCodeTypeConstants.SERVICE_TIME_OUT:
            case SmsCodeTypeConstants.DEVICE_NO_BINDING_RETURN_NOTIFY:
            case SmsCodeTypeConstants.DEVICE_NO_BINDING_NOTIFY:
                parameter.put("name", obj[0]);
                break;
            case SmsCodeTypeConstants.RECEIVE_COUPON:
                parameter.put("money", obj[0]);
                parameter.put("time", obj[1]);
                break;
            case SmsCodeTypeConstants.DEPOSIT:
                parameter.put("money", obj[0]);
                break;
            case SmsCodeTypeConstants.WITHHOLDING_NOTICE:
            case SmsCodeTypeConstants.WITHHOLDING_WX_NOTICE:
                parameter.put("number", obj[0]);
                parameter.put("money", obj[1]);
                parameter.put("date", obj[2]);
                break;
            case SmsCodeTypeConstants.BATTERY_RENTAL_NOTICE:
                parameter.put("name", obj[0]);
                parameter.put("money", obj[1]);
                parameter.put("date", obj[2]);
                break;
            case SmsCodeTypeConstants.MANUFACTOR:
            case SmsCodeTypeConstants.ADD_MERCHANTS:
            case SmsCodeTypeConstants.CHANNEL_PWD:
            case SmsCodeTypeConstants.BUSINESS_SUB_ACCOUNT:
            case SmsCodeTypeConstants.ADD_CHANNEL:
                parameter.put("company", obj[0]);
                parameter.put("name", obj[1]);
                parameter.put("pwd", obj[2]);
                break;
            case SmsCodeTypeConstants.WITHHOLDING_WX_BUY_NOTICE:
                parameter.put("number", obj[0]);
                parameter.put("date", obj[1]);
                parameter.put("money", obj[2]);
                parameter.put("rank", obj[3]);
                parameter.put("total", obj[4]);
                break;
            case SmsCodeTypeConstants.RENEWAL:
                parameter.put("number", obj[0]);
                parameter.put("money", obj[1]);
                parameter.put("day", obj[2]);
                break;
            case SmsCodeTypeConstants.RECOMMEND:
                parameter.put("name", obj[0]);
                parameter.put("money", obj[1]);
                break;
            case SmsCodeTypeConstants.MONET_NOTIFY:
                break;
            case SmsCodeTypeConstants.REJECT_RETURN:
                parameter.put("reason", obj[0]);
                break;
            case SmsCodeTypeConstants.REJECT_VIOLATE:
                parameter.put("number", obj[0]);
                parameter.put("time", obj[1]);
                parameter.put("address", obj[2]);
                parameter.put("reason", obj[3]);
                parameter.put("money1", obj[4]);
                parameter.put("money2", obj[5]);
                break;
            case SmsCodeTypeConstants.RENT_WITHDRAWAL_PAY:
                parameter.put("number", obj[0]);
                parameter.put("money1", obj[1]);
                break;
            case SmsCodeTypeConstants.RETURN_DEVICE_COUPON:
                parameter.put("name", obj[0]);
                parameter.put("totalmoney", obj[1]);
                break;
            case SmsCodeTypeConstants.BATTERY_PERIOD_MERCHANTS_NOTIFY:
                parameter.put("name", obj[0]);
                parameter.put("title", obj[1]);
                parameter.put("date", obj[2]);
                parameter.put("money", obj[3]);
                break;
            case SmsCodeTypeConstants.BATTERY_PERIOD_USER_NOTIFY:
                parameter.put("name", obj[0]);
                parameter.put("date", obj[1]);
                parameter.put("title", obj[2]);
                parameter.put("type", obj[3]);
                parameter.put("money", obj[4]);
                parameter.put("day", obj[5]);
                break;
            case SmsCodeTypeConstants.BATTERY_RENEWAL_PAY_USER_NOTIFY:
            case SmsCodeTypeConstants.BATTERY_RENEWAL_TRIGGER_USER_NOTIFY:
                parameter.put("name", obj[0]);
                parameter.put("brand", obj[1]);
                parameter.put("time", obj[2]);
                break;
            case SmsCodeTypeConstants.BATTERY_RETURN_PAY_NOTIFY:
                parameter.put("brand-name", obj[0]);
                parameter.put("money1", obj[1]);
                break;
            case SmsCodeTypeConstants.BATTERY_RETURN_WITHDRAWAL_NOTIFY:
                parameter.put("brand-name", obj[0]);
                parameter.put("money1", obj[1]);
                parameter.put("money2", obj[2]);
                break;
            case SmsCodeTypeConstants.ACCOUNT_NO_MONEY_NOTIFY:
                parameter.put("company", obj[0]);
                break;
        }
        return parameter;
    }

}
