package com.hw.system.vo.statistics;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hw.common.core.constants.HttpConstants;

import java.io.Serializable;
import java.util.List;

/**
 * @Description 商户经营统计使用
 * @PackageName com.hw.system.vo.statistics
 * @Classname TableDataMerchantsOperateInfo
 * @Author hewen
 * @Date 2023/8/30 11:48
 */
public class TableDataMerchantsOperateInfo<T> implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 总记录数 */
	private long total;

	/** 列表数据 */
	private List<T> data;

	/**
	 * 统计数据
	 */
	private T statistics;

	/**
	 * 是否成功
	 */
	private boolean success;

	/** 消息状态码 */
	private int code;

	/** 消息内容 */
	private String msg;

	public long getTotal() {
		return total;
	}

	public void setTotal(long total) {
		this.total = total;
	}

	public List<T> getData() {
		return data;
	}

	public void setData(List<T> data) {
		this.data = data;
	}

	public T getStatistics() {
		return statistics;
	}

	public void setStatistics(T statistics) {
		this.statistics = statistics;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public TableDataMerchantsOperateInfo() {
	}

	public TableDataMerchantsOperateInfo(boolean success) {
		this.success = success;
	}

	public TableDataMerchantsOperateInfo(IPage<T> iPage) {
		this.data = iPage.getRecords();
		this.total = iPage.getTotal();
	}

	public void setDataPage(IPage<T> iPage) {
		this.data = iPage.getRecords();
		this.total = iPage.getTotal();
	}

	public boolean adopt() {
		return HttpConstants.HTTP_RES_CODE_200.getKey() == this.code;
	}

	public boolean fail() {
		return HttpConstants.HTTP_RES_CODE_200.getKey() != this.code;
	}

	public TableDataMerchantsOperateInfo<T> success() {
		this.code = HttpConstants.HTTP_RES_CODE_200.getKey();
		this.msg = HttpConstants.HTTP_RES_CODE_200.getDesc();
		this.success = true;
		return this;
	}

	public TableDataMerchantsOperateInfo<T> success(String message) {
		this.code = HttpConstants.HTTP_RES_CODE_200.getKey();
		this.msg = message;
		this.success = true;
		return this;
	}

	public TableDataMerchantsOperateInfo<T> success(List<T> data, String message) {
		this.code = HttpConstants.HTTP_RES_CODE_200.getKey();
		this.msg = message;
		this.success = true;
		this.data = data;
		return this;
	}

	public TableDataMerchantsOperateInfo<T> success(String message, long total, List<T> data) {
		this.code = HttpConstants.HTTP_RES_CODE_200.getKey();
		this.total = total;
		this.msg = message;
		this.success = true;
		this.data = data;
		return this;
	}

	public TableDataMerchantsOperateInfo<T> error() {
		this.code = HttpConstants.HTTP_RES_CODE_500.getKey();
		this.msg = HttpConstants.HTTP_RES_CODE_500.getDesc();
		this.success = false;
		return this;
	}

	public TableDataMerchantsOperateInfo<T> error(String message) {
		this.code = HttpConstants.HTTP_RES_CODE_500.getKey();
		this.msg = message;
		this.success = false;
		return this;
	}

	public TableDataMerchantsOperateInfo<T> error(Integer code, String message) {
		this.code = code;
		this.msg = message;
		this.success = false;
		return this;
	}

}
