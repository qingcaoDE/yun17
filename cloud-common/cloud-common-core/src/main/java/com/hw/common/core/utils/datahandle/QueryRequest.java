package com.hw.common.core.utils.datahandle;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.constants.DeleteFlag;
import com.hw.common.core.req.PageReq;
import lombok.Data;
import lombok.ToString;

import jakarta.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

@Data
@ToString
public class QueryRequest implements Serializable {

    private static final long serialVersionUID = -4869594085374385813L;

    private static final int MAX_SELECT = 30000;

    /**
     * 当前页面数据量
     */
    private int pageSize = 10;

    /**
     * 当前页码
     */
    private int pageNum = 1;

    /**
     * 排序字段
     */
    private String field;

    /**
     * 排序规则，asc升序，desc降序
     */
    private String order;

    /**
     * 查询条件
     */
    private Map<String, Object> params;

    /**
     * 是否分页
     */
    private Boolean isPage = true;

    /**
     *
     */
    public QueryRequest() {

    }

    /**
     * @param request
     */
    public QueryRequest(HttpServletRequest request) {
        if (params == null) {
            params = new HashMap<>();
        }
        setRequest(request);
    }

    /**
     * 封装请求
     *
     * @param request
     */
    public void setRequest(HttpServletRequest request) {
        Enumeration<String> names = request.getParameterNames();
        while (names.hasMoreElements()) {
            String name = (String) names.nextElement();
            Object value = request.getParameter(name);
            if ("pageNum".equalsIgnoreCase(name)) {
                setPageNum(Integer.parseInt(value.toString()));
                continue;
            }
            if ("pageSize".equalsIgnoreCase(name)) {
                setPageSize(Integer.parseInt(value.toString()));
                continue;
            }
            if ("order".equalsIgnoreCase(name)) {
                setOrder((String) value);
            }
            addParam(name, value);
        }
        if (order != null && !"".equals(order) && params != null && params.get("field") != null &&
                params.get("order") != null) {
            setOrder(params.get("field") + " " + params.get("order"));
        }
    }

    /**
     * 获取参数
     *
     * @param paramName
     * @return
     */
    public Object getParam(String paramName) {
        if (params == null) return null;
        if (params.containsKey(paramName)) {
            return params.get(paramName);
        } else {
            return null;
        }
    }

    /**
     * 添加参数
     *
     * @param name
     * @param value
     */
    public void addParam(String name, Object value) {
        if (params == null) {
            params = new HashMap<>();
        }
        params.put(name, value);
    }

    /**
     *
     */
    public void addDefault() {
        //添加默认排序
        Object order = this.getParam("order");
        if (order == null || "".equals(order)) {
            this.addParam("order", "update_time desc");
        }
        Object flag = this.getParam("status");
        if (flag == null || "".equals(flag)) {
            this.addParam("status", DeleteFlag.UN_DELETE.getKey());
        }
    }

    /**
     * @param isPage
     */
    public void setIsPage(boolean isPage) {
        this.isPage = isPage;
        if (!isPage) {
            setPageSize(MAX_SELECT);
        }
    }

    /**
     * @Description (获取分页条件)
     * @Date 2023/3/24 10:39
     * @param queryRequest
     * @Return com.baomidou.mybatisplus.extension.plugins.pagination.Page<T>
     * @Throws
     * @Author hewen
     */
    public static <T> Page<T> getPage(QueryRequest queryRequest) {
        Page<T> page;
        if ((queryRequest.getPageNum() == 0 && queryRequest.getPageSize() == 0) ||
                !queryRequest.getIsPage()) {
            page = new Page<>(1, -1);
            page.setMaxLimit(Long.MAX_VALUE);
        } else {
            page = new Page<>(queryRequest.getPageNum(), queryRequest.getPageSize());
        }
        return page;
    }

    /**
     * @Description (获取分页条件)
     * @Date 2023/3/24 10:39
     * @Return com.baomidou.mybatisplus.extension.plugins.pagination.Page<T>
     * @Throws
     * @Author hewen
     */
    public static <T> Page<T> getPage(PageReq req) {
        Page<T> page;
        if ((req.getPageNum() == 0 && req.getPageSize() == 0)) {
            page = new Page<>(1, -1);
            page.setMaxLimit(Long.MAX_VALUE);
        } else {
            page = new Page<>(req.getPageNum(), req.getPageSize());
        }
        return page;
    }

    /**
     * @Description (获取分页条件)
     * @Date 2023/3/24 17:29
     * @param pageNum
     * @param pageSize
     * @Return com.baomidou.mybatisplus.extension.plugins.pagination.Page<T>
     * @Throws
     * @Author hewen
     */
    public static <T> Page<T> getPage(Integer pageNum, Integer pageSize) {
        Page<T> page;
        if (noPaging(pageNum, pageSize)) {
            page = new Page<>(1, -1);
            page.setMaxLimit(Long.MAX_VALUE);
        } else {
            page = new Page<>(pageNum, pageSize);
        }
        return page;
    }

    /**
     * @Description (是否不分页)
     * @Date 2023/4/1 0:28
     * @param pageNum
     * @param pageSize
     * @Return boolean
     * @Throws
     * @Author hewen
     */
    public static boolean noPaging(Integer pageNum, Integer pageSize) {
        return (pageNum == null || pageSize == null) ||
                (pageNum == 0 && pageSize == 0);
    }

}