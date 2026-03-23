package com.hw.common.core.utils.datahandle;

import jakarta.servlet.http.HttpServletRequest;

import java.lang.reflect.Method;
import java.sql.Clob;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class PageData extends HashMap implements Map {

	private static final long serialVersionUID = 1L;

	Map map = null;

	HttpServletRequest request;

	private static PageData pagedata;

	public static PageData getInstance() {
		if (pagedata == null) {
			pagedata = new PageData();
		}
		return pagedata;
	}

	public PageData(HttpServletRequest request, String type) {
		this.request = request;
		this.map = request.getParameterMap();

		if ("ParameterMap".equals(this.map.getClass().getSimpleName())) {
			try {
				Method method = this.map.getClass().getMethod("setLocked",
						new Class[]{Boolean.TYPE});
				method.invoke(this.map, Boolean.FALSE);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public PageData(HttpServletRequest request) {
		this.request = request;
		Map properties = request.getParameterMap();
		Map returnMap = new HashMap();
		Iterator entries = properties.entrySet().iterator();

		String name = "";
		String value = "";
		while (entries.hasNext()) {
			Entry entry = (Entry) (Entry) entries.next();
			name = (String) entry.getKey();
			Object valueObj = entry.getValue();
			if (valueObj == null) {
				value = "";
			} else if ((valueObj instanceof String[])) {
				String[] values = (String[]) valueObj;
				for (int i = 0; i < values.length; i++) {
					value = values[i] + ",";
				}
				value = value.substring(0, value.length() - 1);
			} else {
				value = valueObj.toString();
			}
			returnMap.put(name, value);
		}
		this.map = returnMap;
	}

	public PageData() {
		this.map = new HashMap();
	}

	@Override
	public Object get(Object key) {
		Object obj = null;
		if ((this.map.get(key) instanceof Object[])) {
			Object[] arr = (Object[]) this.map.get(key);
			obj =
					this.request.getParameter((String) key) == null ? arr : this.request == null ? arr :
							arr[0];
		} else {
			obj = this.map.get(key);
		}
		return obj;
	}

	@Override
	public Object put(Object key, Object value) {
		if ((value instanceof Clob)) {
			Clob objClob = (Clob) value;
			try {
				return this.map.put(key, objClob.getSubString(1L, (int) objClob.length()));
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return this.map.put(key, value);
	}

}





























