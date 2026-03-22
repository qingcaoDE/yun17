package com.hw.common.core.utils.export;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.excel.write.builder.ExcelWriterBuilder;
import com.alibaba.excel.write.handler.SheetWriteHandler;
import com.alibaba.excel.write.handler.WriteHandler;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteWorkbookHolder;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.hw.common.core.utils.date.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @Description (文档工具类)
 * @PackageName com.hw.utils.export
 * @Classname ExcelUtil
 * @Author hewen
 * @Date 2022/12/13 13:43
 */
@Slf4j
public class ExcelUtil {

    //新格式
    private static final String APPLICATION = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

    private static final String CONTENT_DISPOSITION = "Content-disposition";

    private static final String ATTACHMENT = "attachment;filename*=utf-8''";

    private static final String UTF8 = "utf-8";

    private static final String FILE_SUFFIX = ".xlsx";

    /**
     * 每个sheet存储的记录数 100W
     */
    private static final Integer PER_SHEET_ROW_COUNT = 1000000;

    /**
     * 每次向EXCEL写入的记录数(查询每页数据大小) 20W
     */
    private static final Integer PER_WRITE_ROW_COUNT = 200000;

    /**
     * 排除索引下标的可变形参
     */
    public static void autoExport(HttpServletResponse response, String name, List<?> list,
                                  Integer... excludeColumnIndexes) {
        //Collections.singletonList
        String fileName = name + "_" + DateUtil.getDateFormat(new Date(), DateUtil.DATE_SPLIT_PATTERN);
        ExcelUtil.autoExport(response, fileName, name, list,
                Arrays.asList(excludeColumnIndexes), null);
    }

    /**
     * 排除的字段名可变形参
     */
    public static void autoExport(HttpServletResponse response, String name, List<?> list,
                                  String... excludeColumnFieldNames) {
        String fileName = name + "_" + DateUtil.getDateFormat(new Date(), DateUtil.DATE_SPLIT_PATTERN);
        ExcelUtil.autoExport(response, fileName, name, list,
                null, Arrays.asList(excludeColumnFieldNames));
    }

    /**
     * 排除的字段名数组
     */
    public static void autoExport(HttpServletResponse response, String name, List<?> list,
                                  List<String> excludeColumnFieldNames) {
        String fileName = name + "_" + DateUtil.getDateFormat(new Date(), DateUtil.DATE_SPLIT_PATTERN);
        ExcelUtil.autoExport(response, fileName, name, list, null, excludeColumnFieldNames);
    }

    /**
     * 基本方式
     * @param response
     * @param name 文件名称
     * @param list 数据数组
     */
    public static void autoExport(HttpServletResponse response, String name, List<?> list) {
        String fileName = name + "_" + DateUtil.getDateFormat(new Date(), DateUtil.DATE_SPLIT_PATTERN);
        ExcelUtil.autoExport(response, fileName, name, list,
                null, null);
    }

    /**
     * 不太精确的自动列宽导出 不准确的地方请自己手动修改列宽
     * @param response
     * @param fileName 文件名称
     * @param sheetName 表格名称
     * @param list 数据数组
     * @param excludeColumnIndexes 需要排除的下标索引
     * @param excludeColumnFieldNames 需要排除的字段名
     */
    public static void autoExport(HttpServletResponse response, String fileName,
                                  String sheetName, List<?> list,
                                  List<Integer> excludeColumnIndexes,
                                  List<String> excludeColumnFieldNames) {
        try {
            response.setContentType(APPLICATION);
            response.setCharacterEncoding(UTF8);
            fileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replaceAll("\\+", "%20");
            response.setHeader(CONTENT_DISPOSITION, ATTACHMENT + fileName + FILE_SUFFIX);
            int lastFilterCol = getLastFilterCol(list);
            ExcelWriterBuilder write = EasyExcel.write(response.getOutputStream(),
                    !list.isEmpty() ? list.get(0).getClass() : null);
            write.sheet(sheetName)
                    //表格最长匹配原则 可通过指定列的长度规避该配置
                    .registerWriteHandler(new CustomCellWriteHandler())
                    //锁定首行
                    .registerWriteHandler(new FreezeAndFilterHandler(lastFilterCol))
                    //设置表格内容居中显示策略
                    .registerWriteHandler(getStyleStrategy())
                    //忽略的下标索引
                    .excludeColumnIndexes(excludeColumnIndexes)
                    //忽略的字段
                    .excludeColumnFieldNames(excludeColumnFieldNames)
                    .doWrite(list);
        } catch (IOException e) {
            log.info("下载异常,文件:" + fileName, e);
        }
    }

    /**
     * @Description (不太精确的自动列宽导出 分批次)
     * @Date 2023/4/20 11:57
     * @Return void
     * @Throws
     * @Author hewen
     */
    public static void autoExport(HttpServletResponse response, String fileName, String sheetName, List<?> list, int batchSize) {
        try {
            response.setContentType(APPLICATION);
            response.setCharacterEncoding(UTF8);
            fileName = URLEncoder.encode(fileName, UTF8).replaceAll("\\+", "%20");
            response.setHeader(CONTENT_DISPOSITION, ATTACHMENT + fileName + FILE_SUFFIX);
            Object[] dataArray = list.toArray();
            int totalDataCount = dataArray.length;
            int batchCount = totalDataCount / batchSize + (totalDataCount % batchSize > 0 ? 1 : 0);
            int lastFilterCol = getLastFilterCol(list);
            for (int i = 0; i < batchCount; i++) {
                int fromIndex = i * batchSize;
                int toIndex = Math.min(fromIndex + batchSize, totalDataCount);
                Object[] batchData = Arrays.copyOfRange(dataArray, fromIndex, toIndex);
                EasyExcel.write(response.getOutputStream(), batchData.getClass())
                        .sheet(sheetName)
                        .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                        .registerWriteHandler(new FreezeAndFilterHandler(lastFilterCol))
                        .registerWriteHandler(getStyleStrategy())
                        .doWrite(Arrays.asList(batchData));
            }
        } catch (IOException e) {
            log.error("导出数据异常：", e);
        }
    }


    /**
     * @Description (多sheet导出)
     * @Date 2023/1/10 14:37
     * @Return void
     * @Throws
     * @Author hewen
     */
    public static void autoExport(HttpServletResponse response,
                                  String fileName,
                                  List<List<?>> list,
                                  List<String> sheetNames,
                                  List<Class<?>> heads) {
        try {
            response.setContentType(APPLICATION);
            response.setCharacterEncoding(UTF8);
            fileName = URLEncoder.encode(fileName, UTF8).replaceAll("\\+", "%20");
            response.setHeader(CONTENT_DISPOSITION, ATTACHMENT + fileName + FILE_SUFFIX);
            int lastFilterCol = getLastFilterCol(list);
            ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream())
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .registerWriteHandler(new FreezeAndFilterHandler(lastFilterCol))
                    .registerWriteHandler(getStyleStrategy())
                    .build();
            for (int i = 0; i < list.size(); i++) {
                WriteSheet writeSheet = EasyExcel.writerSheet(i, sheetNames.get(i))
                        .head(heads.get(i)).build();
                excelWriter.write(list.get(i), writeSheet);
            }
            excelWriter.finish();
        } catch (IOException e) {
            log.info("下载异常,文件:" + fileName, e);
        }
    }


    /**
     * @Description (导出 批注)
     * @Date 2022/12/13 14:34
     * @Return void
     * @Throws
     * @Author hewen
     */
    public static void autoExport(HttpServletResponse response, String fileName, List<?> list, WriteHandler writeHandler, Class<?> head) throws Exception {
        response.setContentType(APPLICATION);
        response.setCharacterEncoding(UTF8);
        String fileNameCode = URLEncoder.encode(fileName, StandardCharsets.UTF_8.toString());
        response.setHeader(CONTENT_DISPOSITION, ATTACHMENT + fileNameCode + FILE_SUFFIX);
        int lastFilterCol = getLastFilterCol(list);
        EasyExcel.write(response.getOutputStream(), head)
                .inMemory(Boolean.TRUE).registerWriteHandler(writeHandler)
                .sheet(fileName)
                .registerWriteHandler(new FreezeAndFilterHandler(lastFilterCol))
                .registerWriteHandler(getStyleStrategy())
                .doWrite(list);
    }


    /**
     * @Description (设置表格内容居中显示策略)
     * @Date 2023/1/10 10:19
     * @param
     * @Return com.alibaba.excel.write.style.HorizontalCellStyleStrategy
     * @Throws
     * @Author hewen
     */
    private static HorizontalCellStyleStrategy getStyleStrategy() {
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        //设置背景颜色
        headWriteCellStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        //设置头字体
        WriteFont headWriteFont = new WriteFont();
        headWriteFont.setFontHeightInPoints((short) 14);
        headWriteFont.setBold(true);
        headWriteCellStyle.setWriteFont(headWriteFont);
        //设置头居中
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        //设置头垂直居中
        headWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headWriteCellStyle.setLocked(true);
        //设置 自动换行
        headWriteCellStyle.setWrapped(true);
        // 内容策略
        WriteCellStyle writeCellStyle = new WriteCellStyle();
        // 设置内容水平居中
        writeCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        //设置垂直居中
        writeCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        writeCellStyle.setLocked(true);
        return new HorizontalCellStyleStrategy(headWriteCellStyle, writeCellStyle);
    }


    /**
     * 读取excel文件
     * @param file 文件
     * @param clazz 模板类
     * @return java.util.List
     */
    public static <T> List<T> read(MultipartFile file, Class<T> clazz) {
        try {
            return EasyExcel.read(new BufferedInputStream(file.getInputStream())).head(clazz).sheet()
                    .doReadSync();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<LinkedHashMap<Integer, Object>> readExcel(InputStream inputStream) {
        return EasyExcel.read(inputStream).headRowNumber(0).autoCloseStream(true).doReadAllSync();
    }

    public static List<LinkedHashMap<Integer, Object>> readExcel(InputStream inputStream, String sheetName) {
        return EasyExcel.read(inputStream).headRowNumber(0).autoCloseStream(true).sheet(sheetName).doReadSync();
    }

    public static List<LinkedHashMap<Integer, Object>> readExcel(InputStream inputStream, Integer sheetIndex) {
        return EasyExcel.read(inputStream).headRowNumber(0).autoCloseStream(true).sheet(sheetIndex).doReadSync();
    }

    public static Map<String, List<LinkedHashMap<Integer, Object>>> readNameExcel(InputStream inputStream, List<ReadSheet> readSheets) {
        SyncManySheetNameReadListener syncReadListener = new SyncManySheetNameReadListener();
        EasyExcel.read(inputStream).registerReadListener(syncReadListener).autoCloseStream(true)
                .build().read(readSheets).finish();
        return syncReadListener.getMap();
    }

    public static Map<Integer, List<LinkedHashMap<Integer, Object>>> readIndexExcel(InputStream inputStream, List<ReadSheet> readSheets) {
        SyncManySheetIndexReadListener syncReadListener = new SyncManySheetIndexReadListener();
        EasyExcel.read(inputStream).registerReadListener(syncReadListener).autoCloseStream(true)
                .build().read(readSheets).finish();
        return syncReadListener.getMap();
    }

    public static Map<String, List<LinkedHashMap<Integer, Object>>> readExcel(List<String> sheetNames, InputStream is) {
        Map<String, List<LinkedHashMap<Integer, Object>>> data;
        if (sheetNames.isEmpty()) {
            data = new HashMap<>();
            data.put("", ExcelUtil.readExcel(is));
        } else {
            List<ReadSheet> list = new ArrayList<>();
            for (String name : sheetNames) {
                list.add(new ReadSheet(null, name));
            }
            data = readNameExcel(is, list);
        }
        return data;
    }

    public static String getAsString(LinkedHashMap<Integer, Object> cell, int i) {
        Object o = cell.get(i);
        if (o == null) {
            return null;
        }
        return o.toString();
    }

    private static class SyncManySheetNameReadListener extends AnalysisEventListener<Object> {

        private final Map<String, List<LinkedHashMap<Integer, Object>>> map = new HashMap<>();

        public SyncManySheetNameReadListener() {
        }

        @SuppressWarnings("unchecked")
        public void invoke(Object object, AnalysisContext context) {
            map.computeIfAbsent(context.readSheetHolder().getSheetName(),
                    a -> new ArrayList<>()).add((LinkedHashMap<Integer, Object>) object);
        }

        public void doAfterAllAnalysed(AnalysisContext context) {
        }

        public Map<String, List<LinkedHashMap<Integer, Object>>> getMap() {
            return this.map;
        }

    }

    private static class SyncManySheetIndexReadListener extends AnalysisEventListener<Object> {

        private final Map<Integer, List<LinkedHashMap<Integer, Object>>> map = new HashMap<>();

        public SyncManySheetIndexReadListener() {
        }
        @SuppressWarnings("unchecked")
        public void invoke(Object object, AnalysisContext context) {
            map.computeIfAbsent(context.readSheetHolder().getSheetNo(),
                    a -> new ArrayList<>()).add((LinkedHashMap<Integer, Object>) object);
        }

        public void doAfterAllAnalysed(AnalysisContext context) {
        }

        public Map<Integer, List<LinkedHashMap<Integer, Object>>> getMap() {
            return this.map;
        }

    }

    /**
     * @Description 获取数据列表的筛选列数
     * @Date 2024/1/10 12:09
     * @param list
     * @Return int
     * @Throws
     * @Author hewen
     */
    private static int getLastFilterCol(List<?> list) {
        if (list.isEmpty()) {
            return 0;
        }
        Object firstItem = list.get(0);
        Class<?> aClass = firstItem.getClass();
        //下标0开始计算
        int totalFields = -1;
        for (Field field : aClass.getDeclaredFields()) {
            if(field.isAnnotationPresent(ExcelProperty.class)){
                totalFields += 1;
            }
        }
        Class<?> superclass = aClass.getSuperclass();
        while (superclass != null && superclass != Object.class) {
            for (Field field : superclass.getDeclaredFields()) {
                if(field.isAnnotationPresent(ExcelProperty.class)){
                    totalFields += 1;
                }
            }
            superclass = superclass.getSuperclass();
        }
        return totalFields;
    }

    //档过滤器，锁定首行
    static class FreezeAndFilterHandler implements SheetWriteHandler {

        //表示要冻结的列数
        public int colSplit = 0;
        //表示要冻结的行数
        public int rowSplit = 1;
        //表示被固定列右边第一列的列号
        public int leftmostColumn = 0;
        //表示被固定行下边第一列的行号
        public int topRow = 1;
        //表示最后一列需要过滤的列号
        public int lastFilterCol = 0;

        public FreezeAndFilterHandler() {

        }

        public FreezeAndFilterHandler(int lastFilterCol) {
            this.lastFilterCol = lastFilterCol;
        }

        @Override
        public void beforeSheetCreate(WriteWorkbookHolder writeWorkbookHolder, WriteSheetHolder writeSheetHolder) {

        }

        @Override
        public void afterSheetCreate(WriteWorkbookHolder writeWorkbookHolder, WriteSheetHolder writeSheetHolder) {
            Sheet sheet = writeSheetHolder.getSheet();
            //锁定窗口
            sheet.createFreezePane(colSplit, rowSplit, leftmostColumn, topRow);
//            public String autoFilterRange = "1:1";
//            sheet.setAutoFilter(CellRangeAddress.valueOf(autoFilterRange));
            sheet.setAutoFilter(new CellRangeAddress(0, 0, 0, lastFilterCol));
        }

    }

}
