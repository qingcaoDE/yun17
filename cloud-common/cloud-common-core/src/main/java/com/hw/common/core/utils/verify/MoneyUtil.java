package com.hw.common.core.utils.verify;

import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class MoneyUtil {

    //金额取整
    public static BigDecimal divide100(Long money) {
        if (money == null || money == 0) {
            return new BigDecimal(new BigDecimal("0.00").stripTrailingZeros().toPlainString());
        }
        return new BigDecimal(new BigDecimal(money.toString())
                .divide(new BigDecimal("100"), 2, RoundingMode.UP)
                .stripTrailingZeros().toPlainString());
    }

    //金额取整
    public static BigDecimal divide100(BigDecimal money) {
        if (money == null || money.equals(new BigDecimal("0"))) {
            return new BigDecimal(new BigDecimal("0.00").stripTrailingZeros().toPlainString());
        }
        return new BigDecimal(money
                .divide(new BigDecimal("100"), 2, RoundingMode.UP)
                .stripTrailingZeros().toPlainString());
    }

    //元单位字符串返回分单位Long
    public static long paramsToLong(String values) {
        double dd = NumberUtils.toDouble(values);
        DecimalFormat usFormat = new DecimalFormat("########");
        double ds = NumberUtils.toDouble(String.valueOf(dd * 100));
        return NumberUtils.toLong(usFormat.format(ds), 0);
    }

    public static long paramsToLong(BigDecimal values) {
        DecimalFormat usFormat = new DecimalFormat("########");
        double ds = NumberUtils.toDouble(String.valueOf(values.doubleValue() * 100));
        return NumberUtils.toLong(usFormat.format(ds), 0);
    }


    public static String paramsLongToString(long values) {
        DecimalFormat df = new DecimalFormat("0.00");
        double d = NumberUtils.toDouble(String.valueOf(values / (float) 100));
        return df.format(d);
    }

    public static long paramsToLong2(String values) {
        double dd = NumberUtils.toDouble(values);
        DecimalFormat usFormat = new DecimalFormat("########");
        double ds = NumberUtils.toDouble(String.valueOf(dd));
        return NumberUtils.toLong(usFormat.format(ds), 0);
    }

    public static double sum(double d1, double d2) {
        BigDecimal bd1 = new BigDecimal(Double.toString(d1));
        BigDecimal bd2 = new BigDecimal(Double.toString(d2));
        return bd1.add(bd2).doubleValue();
    }


    /**
     * double 相减
     *
     * @param d1
     * @param d2
     * @return
     */
    public static double sub(double d1, double d2) {
        BigDecimal bd1 = new BigDecimal(Double.toString(d1));
        BigDecimal bd2 = new BigDecimal(Double.toString(d2));
        return bd1.subtract(bd2).doubleValue();
    }

    /**
     * double 乘法
     *
     * @param d1
     * @param d2
     * @return
     */
    public static double mul(double d1, double d2) {
        BigDecimal bd1 = new BigDecimal(Double.toString(d1));
        BigDecimal bd2 = new BigDecimal(Double.toString(d2));
        return bd1.multiply(bd2).doubleValue();
    }

    public static double div(double d1, double d2, int scale) {
        //  当然在此之前，你要判断分母是否为0，
        //  为0你可以根据实际需求做相应的处理
        BigDecimal bd1 = new BigDecimal(Double.toString(d1));
        BigDecimal bd2 = new BigDecimal(Double.toString(d2));
        return bd1.divide(bd2, scale, BigDecimal.ROUND_HALF_UP).doubleValue();
    }
}
