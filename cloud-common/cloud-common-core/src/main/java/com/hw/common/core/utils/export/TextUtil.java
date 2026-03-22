package com.hw.common.core.utils.export;

import org.apache.commons.lang3.StringUtils;

/**
 * @Description (本处理工具)
 * @PackageName com.hw.supere.util
 * @Classname TextUtil
 * @Author hewen
 * @Date 2023/4/13 16:27
 */
public class TextUtil {

    /**
     * @Description (清除富文本代码)
     * @Date 2023/4/13 16:28
     * @param text
     * @Return void
     * @Throws
     * @Author hewen
     */
    public static String replaceAll(String text) {
        if (StringUtils.isBlank(text)) {
            return text;
        }
        final String pattern = "<[^>]*>|<a>\\s*|t|r|n</a>|&[a-z]+;";
        final String replacement = "";
//        text = text.replaceAll("</?[^>]+>", replacement);
//        text = text.replaceAll("<a>\\s*|t|r|n</a>", replacement);
//        text = text.replaceAll("&[a-z]+;", replacement);
        // 使用正则表达式一次性替换所有匹配项
        return text.replaceAll(pattern, replacement);
    }

}
