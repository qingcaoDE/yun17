package com.hw.system.controller.system;

import com.hw.common.core.annotation.RequestJson;
import com.hw.common.core.entity.common.CustomerServiceChat;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.system.req.system.CustomerServiceChatListReq;
import com.hw.system.service.common.CustomerServiceChatService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;

/**
 * @Description 客服聊天记录控制层
 * @PackageName com.hw.system.controller.system
 * @Classname CustomerServiceChatController
 * @Author hewen
 * @Date 2024/1/16 12:14
 */
@RestController
@RequestMapping("/customerServiceChat")
public class CustomerServiceChatController {

	@Resource
	private CustomerServiceChatService customerServiceChatService;

	@PostMapping("/getList")
	public TableDataInfo<CustomerServiceChat> getList(@RequestBody CustomerServiceChatListReq req) {
		return customerServiceChatService.getList(req);
	}

	@PostMapping("/getRecord")
	public TableDataInfo<CustomerServiceChat> getRecord(@RequestJson(value = "userAccount", required = true) String userAccount) {
		return customerServiceChatService.getRecord(userAccount);
	}

	@GetMapping("/getRecord/exportData")
	public void getRecordExportData(@RequestJson(value = "userAccount", required = true) String userAccount, HttpServletResponse response) {
		customerServiceChatService.getRecordExportData(userAccount, response);
	}

}
