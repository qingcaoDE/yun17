package com.hw.system.task;

import com.hw.common.core.configure.SpringUtils;
import com.hw.common.core.constants.SmsCodeTypeConstants;
import com.hw.common.core.utils.sms.SmsMsgUtil;
import com.hw.system.service.common.SmsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.concurrent.RecursiveAction;

/**
 * description:
 * author:dyx
 * date:2024/1/13 14:25
 **/
@Slf4j
public class SendPhoneMessageTask extends RecursiveAction {
    private static final long serialVersionUID = -3697994331615952590L;

    private static final int DEFAULT_CAPACITY = 20;

    /**
     * 发送短信编码
     */
    private String code;

    /**
     * 发送短信手机号
     */
    private List<String> phones;

    public SendPhoneMessageTask(String code, List<String> phones) {
        this.code = code;
        this.phones = phones;
    }

    @Override
    protected void compute() {
        if (CollectionUtils.isEmpty(phones)) {
            return;
        }
        int size = phones.size();
        // 分区到达限制直接发送
        if (size <= DEFAULT_CAPACITY) {
            SmsService smsService = SpringUtils.getBean(SmsService.class);
            for (String phone : phones) {
                try {
                    if (phone.length() != 11) {
                        log.info("phone length error {}" , phone);
                        continue;
                    }
                    Map<String, Object> smsMsg = SmsMsgUtil.getSmsMsg(code);
                    log.info("send message phone:{}" , phone);
                    boolean b = smsService.sendSms(phone, code, smsMsg, SmsCodeTypeConstants.T_USER_TYPE, phone);
                    if (!b) {
                        log.warn("send ovedue message failed, phone:{}", phone);
                    }
                } catch (Exception e) {
                    log.error("send message cat exception", e);
                }
            }
        } else {
            int middle = size / 2;
            List<String> left = phones.subList(0, middle);
            List<String> right = phones.subList(middle, size);
            SendPhoneMessageTask leftTask = new SendPhoneMessageTask(code, left);
            SendPhoneMessageTask rightTask = new SendPhoneMessageTask(code, right);
            leftTask.fork();
            rightTask.fork();
            leftTask.join();
            rightTask.join();
        }
    }
}
