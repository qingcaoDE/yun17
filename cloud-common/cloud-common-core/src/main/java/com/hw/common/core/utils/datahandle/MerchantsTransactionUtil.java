package com.hw.common.core.utils.datahandle;

import com.hw.common.core.entity.common.MerchantsTransaction;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description 商户交易工具类
 * @PackageName com.hw.core.utils.datahandle
 * @Classname MerchantsTransactionHandel
 * @Author hewen
 * @Date 2023/10/28 10:28
 */
public class MerchantsTransactionUtil {

	/**
	 * 按事务操作类型获取
	 * @param list
	 * @param transactionActionType 1 进账 2 出
	 * @return
	 */
	public static List<MerchantsTransaction> getByTransactionActionType
	(List<MerchantsTransaction> list, int transactionActionType) {
		return list.stream()
				.filter(e -> e.getTransactionActionType() == transactionActionType)
				.collect(Collectors.toList());
	}

	/**
	 * 按使用类型获取
	 * @param list
	 * @param useType 1 车辆 2 电池 3、电话卡
	 * @return
	 */
	public static List<MerchantsTransaction> getByUseType
	(List<MerchantsTransaction> list, int useType) {
		return list.stream()
				.filter(e -> e.getUseType() == useType)
				.collect(Collectors.toList());
	}

	/**
	 * 统计单个项目总金额
	 * @param list
	 * @param item
	 */
	public static Long getItemMoneyTotal(List<MerchantsTransaction> list, int item) {
		return list.stream()
				.filter(e -> e.getTransactionItem() == item)
				.mapToLong(e -> e.getTransactionAmount() != null ? e.getTransactionAmount() : 0L).sum();
	}

	/**
	 * 统计多个项目总金额
	 * @param list
	 * @param item
	 * @return
	 */
	public static Long getItemMoneyTotal(List<MerchantsTransaction> list, int... item) {
		List<Integer> items = Arrays.stream(item).boxed().collect(Collectors.toList());
		return list.stream()
				.filter(e -> items.contains(e.getTransactionItem()))
				.mapToLong(e -> e.getTransactionAmount() != null ? e.getTransactionAmount() : 0L).sum();
	}

	/**
	 * 统计不同支付类型的总金额
	 * @param list
	 * @param PayType
	 * @return
	 */
	public static Long getItemMoneyTotalByPayType(List<MerchantsTransaction> list, int PayType) {
		return list.stream()
				.filter(e -> e.getPayType() == PayType)
				.mapToLong(e -> e.getTransactionAmount() != null ? e.getTransactionAmount() : 0L).sum();
	}

	/**
	 * 统计单个项目不同支付类型的总金额
	 * @param list
	 * @param item
	 * @param PayType
	 * @return
	 */
	public static Long getItemMoneyTotalByPayType(List<MerchantsTransaction> list, int PayType, int item) {
		return list.stream()
				.filter(e -> e.getPayType() == PayType)
				.filter(e -> e.getTransactionItem() == item)
				.mapToLong(e -> e.getTransactionAmount() != null ? e.getTransactionAmount() : 0L).sum();
	}

	/**
	 * 统计多个项目不同支付类型的总金额
	 * @param list
	 * @param item
	 * @param PayType
	 * @return
	 */
	public static Long getItemMoneyTotalByPayType(List<MerchantsTransaction> list, int PayType, int... item) {
		List<Integer> items = Arrays.stream(item).boxed().collect(Collectors.toList());
		return list.stream()
				.filter(e -> e.getPayType() == PayType)
				.filter(e -> items.contains(e.getTransactionItem()))
				.mapToLong(e -> e.getTransactionAmount() != null ? e.getTransactionAmount() : 0L).sum();
	}

	/**
	 * 统计集合所有金额
	 * @param list
	 */
	public static Long getMoneyTotal(List<MerchantsTransaction> list) {
		return list.stream().mapToLong(e -> e.getTransactionAmount() != null ? e.getTransactionAmount() : 0L).sum();
	}

}
