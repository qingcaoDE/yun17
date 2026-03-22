package com.hw.common.core.utils.bean;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ClassUtil;
import cn.hutool.core.util.ReflectUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;

import java.beans.PropertyDescriptor;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description (继承spring的数据复制机制实现忽略空值)
 * @PackageName com.hw.utils.bean
 * @Classname BeanIgnoreNullUtils
 * @Author hewen
 * @Date 2023/3/13 15:31
 */
public class BeanIgnoreNullUtils {

    private static String[] getNullPropertyNames(Object source) {
        final BeanWrapper src = new BeanWrapperImpl(source);
        PropertyDescriptor[] pds = src.getPropertyDescriptors();
        Set<String> emptyNames = new HashSet<>();
        for (PropertyDescriptor pd : pds) {
            Object srcValue = src.getPropertyValue(pd.getName());
            if (srcValue == null) {
                emptyNames.add(pd.getName());
            }
        }
        String[] result = new String[emptyNames.size()];
        return emptyNames.toArray(result);
    }

    /**
     * @Description (继承spring的数据复制机制实现忽略空值)
     * @Date 2023/3/13 15:35
     * @param src
     * @param target
     * @Return void
     * @Throws
     * @Author hewen
     */
    public static void copyPropertiesIgnoreNull(Object src, Object target) {
        BeanUtils.copyProperties(src, target, getNullPropertyNames(src));
    }

    /**
     * @Description 数组转换 忽略空值
     * @Date 2023/6/12 14:08
     * @param collection
     * @param targetType
     * @Return java.util.List<T>
     * @Throws
     * @Author hewen
     */
    public static <T> List<T> copyToList(Collection<?> collection, Class<T> targetType) {
        if (null == collection) {
            return null;
        } else if (collection.isEmpty()) {
            return new ArrayList<>(0);
        } else {
            return !ClassUtil.isBasicType(targetType) &&
                    String.class != targetType ? collection.stream().map((source) -> {
                T target = ReflectUtil.newInstanceIfPossible(targetType);
                copyPropertiesIgnoreNull(source, target);
                return target;
            }).collect(Collectors.toList()) : Convert.toList(targetType, collection);
        }
    }

}
