package com.hw.supere.controller.common;

import cn.hutool.core.collection.ListUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.req.device.DeviceListReq;
import com.hw.common.core.utils.datahandle.MultithreadingUtil;
import com.hw.common.core.utils.export.ExcelUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/device")
@Slf4j
public class CountDownLatchController {

	@Resource
	ThreadPoolTaskExecutor taskExecutor;

	/**
	 * @Description 导出 CountDownLatch处理数据
	 * @Date 2024/7/10 下午11:09
	 * @param req
	 * @param response
	 * @Return void
	 * @Throws
	 * @Author hewen
	 */
	@GetMapping("/exportData")
	public void exportData(DeviceListReq req, HttpServletResponse response) {
		IPage<Object> iPage = new Page<>();
		List<Object> excelVOS = new LinkedList<>();
		if (!iPage.getRecords().isEmpty()) {
			int size = MultithreadingUtil.getSize(iPage.getRecords().size());
			List<List<Object>> partition = ListUtil.splitAvg(iPage.getRecords(), size);
			CountDownLatch latch = new CountDownLatch(size);
			//用于记录数据顺序
			Map<Integer, List<Object>> map = new HashMap<>();
			for (int i = 0; i < partition.size(); i++) {
				int finalI = i;
				taskExecutor.execute(() -> {
					try {
						List<Object> l = new LinkedList<>();
						for (Object deviceVo : partition.get(finalI)) {
							Object vo = new Object();
							BeanUtils.copyProperties(deviceVo, vo);
							l.add(vo);
						}
						map.put(finalI, l);
					} catch (Exception e) {
						log.error(e.getMessage());
						e.printStackTrace();
					} finally {
						latch.countDown();
					}
				});
			}
			try {
				//noinspection ResultOfMethodCallIgnored
				latch.await(1, TimeUnit.MINUTES);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			//按照数据顺序依次赋值
			for (int i = 0; i < size; i++) {
				excelVOS.addAll(map.get(i));
			}
		}
		ExcelUtil.autoExport(response, "车辆信息", excelVOS);
	}

	/**
	 * 导出百万excel文件
	 * @param response
	 */
	@RequestMapping("/easyexcelexport")
	public void easyExcelExport(HttpServletResponse response){
		try {
			//设置内容类型
			response.setContentType("text/csv");
			//设置响应编码
			response.setCharacterEncoding("utf-8");
			//设置文件名的编码格式,防止文件名乱码
			String fileName = URLEncoder.encode("用户信息", StandardCharsets.UTF_8);
			//固定写法,设置响应头
			response.setHeader("Content-disposition", "attachment;filename="+ fileName + ".xlsx");
			Integer total = 111;
			if (total == 0) {
				log.info("查询无数据");
				return;
			}
			//指定用哪个class进行写出
			ExcelWriter build = EasyExcel.write(response.getOutputStream(), Object.class).build();
			//设置一个sheet页存储所有导出数据
			WriteSheet writeSheet = EasyExcel.writerSheet("sheet").build();
			long pageSize = 10000;
			long pages = total / pageSize;
			long startTime = System.currentTimeMillis();
			//数据量只有一页时直接写出
			if(pages < 1){
				List<Object> users = new  LinkedList<>();
				build.write(users, writeSheet);
			}
			//大数据量时，进行分页查询写入
			for (int i = 0; i <= pages; i++) {
				Page<Object> page = new Page<>();
				page.setCurrent(i + 1);
				page.setSize(pageSize);
				Page<Object> userPage = new Page<>(); //userMapper.selectPage(page, null);
				build.write(userPage.getRecords(), writeSheet);
			}
			build.finish();
			log.info("导出耗时/ms:{},导出数据总条数：{}", System.currentTimeMillis() - startTime, total);
		} catch (Exception e) {
			log.error("easyExcel导出失败，e:{}",e.getMessage(),e);
		}
	}

}
