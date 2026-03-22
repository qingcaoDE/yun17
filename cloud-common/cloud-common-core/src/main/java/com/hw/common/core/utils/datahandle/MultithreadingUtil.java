package com.hw.common.core.utils.datahandle;

/**
 * @Description 多线程处理
 * @PackageName com.hw.core.utils.datahandle
 * @Classname MultithreadingUtil
 * @Author hewen
 * @Date 2023/6/29 16:07
 */
public class MultithreadingUtil {

    /**
     * @Description 根据数据量返回不同的线程数
     * @Date 2023/6/29 16:11
     * @param dataSize
     * @Return int
     * @Throws
     * @Author hewen
     */
    public static int getSize(int dataSize) {
        //同态多线程
        int size;
        if (dataSize > 5000 && dataSize <= 10000) {
            size = 10;
        } else if (dataSize > 10000) {
            size = 16;
        } else if (dataSize >= 1 && dataSize <= 100) {
            size = 1;
        } else {
            size = 2;
        }
        return size;
    }

}
