package com.plat.util.graph;

import java.io.IOException;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.log4j.Logger;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

/**
 * FusionCharts所需xml数据转换
 */
public class FusionXmlUtil {
	private Logger log = Logger.getLogger(getClass());

	public static final String XML_CHART = "chart";
	public static final String XML_CATEGORIES = "categories";
	public static final String XML_CATEGORY = "category";
	public static final String XML_ATTR_SERIES_NAME = "seriesName";
	public static final String XML_DATASET = "dataset";
	public static final String XML_SET = "set";
	public static final String XML_ATTR_VALUE = "value";

	// 元素配置信息String(chart) Map<String,String>(caption="caption"
	// subcaption="subcaption")
	private Map<String, Map<String, String>> elementConfig = new HashMap<String, Map<String, String>>();
	// 维度配置信息Map<String,String>(投放次数,beanAttribute)
	private LinkedHashMap<String, String> dimensionConfig;
	// xml与bean映射配置
	private Map<String, Map<String, String>> xmlBeanConfig;

	public FusionXmlUtil() {
		initDefaultElementConfig();
	}

	/**
	 * 将对象集合转换为fusion所需xml字符串
	 * 
	 * @param objectList
	 * @return
	 */
	public String object2FusionXml(List<Object> objectList, String graphType) {
		Document document = DocumentHelper.createDocument();

		Element xmlChart = document.addElement(XML_CHART);
		addAttrConfigInfo(xmlChart, XML_CHART);

		Element xmlCategories = xmlChart.addElement(XML_CATEGORIES);
		addAttrConfigInfo(xmlCategories, XML_CATEGORIES);

		try {
			for (Object object : objectList) {
				Element xmlCategory = xmlCategories.addElement(XML_CATEGORY);
				addAttrConfigInfo(xmlCategory, XML_CATEGORY);

				Map<String, String> categoryMap = xmlBeanConfig.get(XML_CATEGORY);
				for (Map.Entry<String, String> categoryEntry : categoryMap.entrySet()) {
					xmlCategory.addAttribute(categoryEntry.getKey(),
							BeanUtils.getProperty(object, categoryEntry.getValue()));
				}
			}

			int index = 0;
			for (Map.Entry<String, String> entry : dimensionConfig.entrySet()) {
				Element xmlDataset = xmlChart.addElement(XML_DATASET);
				xmlDataset.addAttribute(XML_ATTR_SERIES_NAME, entry.getKey());
				addAttrConfigInfo(xmlDataset, XML_DATASET);

				if (index < dimensionConfig.size() / 2) {
					xmlDataset.addAttribute("renderAs", graphType);
					xmlDataset.addAttribute("parentYAxis", "P");
				} else {
					xmlDataset.addAttribute("renderAs", graphType);
					xmlDataset.addAttribute("parentYAxis", "S");
				}

				for (Object object : objectList) {
					Element xmlSet = xmlDataset.addElement(XML_SET);
					xmlSet.addAttribute(XML_ATTR_VALUE,
							BeanUtils.getProperty(object, entry.getValue()));
					addAttrConfigInfo(xmlSet, XML_SET);
				}
				index++;
			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error("[FusionCharts所需xml数据转换] [根据属性名称反射获取值发生异常] " + e.getMessage());
		}

		return document2XmlStr(document);
	}

	/**
	 * 文档对象转换xml字符串
	 * 
	 * @param document
	 * @return
	 */
	private String document2XmlStr(Document document) {
		// 输出格式化器
		OutputFormat format = new OutputFormat();
		// 设置缩进:默认缩进2个字符
		format.setIndent(true);
		// 设置换行
		format.setNewlines(true);
		// 设置编码
		format.setEncoding("UTF-8");
		// xml输出器
		StringWriter out = new StringWriter();
		XMLWriter xmlWriter = new XMLWriter(out, format);
		try {
			xmlWriter.write(document);
			xmlWriter.flush();

			log.debug(out.toString());
			return out.toString();
		} catch (IOException e) {
			log.error("[FusionCharts所需xml数据转换] [流写入发生异常] " + e.getMessage());
			e.printStackTrace();
			return "";
		} finally {
			try {
				xmlWriter.close();
				out.close();
			} catch (IOException e) {
				log.error("[FusionCharts所需xml数据转换] [流关闭发生异常] " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

	public Map<String, Map<String, String>> getElementConfig() {
		return elementConfig;
	}

	public void setElementConfig(Map<String, Map<String, String>> elementConfig) {
		this.elementConfig = elementConfig;
	}

	public LinkedHashMap<String, String> getDimensionConfig() {
		return dimensionConfig;
	}

	public void setDimensionConfig(LinkedHashMap<String, String> dimensionConfig) {
		this.dimensionConfig = dimensionConfig;
	}

	public Map<String, Map<String, String>> getXmlBeanConfig() {
		return xmlBeanConfig;
	}

	public void setXmlBeanConfig(Map<String, Map<String, String>> xmlBeanConfig) {
		this.xmlBeanConfig = xmlBeanConfig;
	}

	/**
	 * 添加节点属性信息
	 * 
	 * @param xmlEmployees
	 * @param nodeName
	 */
	private void addAttrConfigInfo(Element xmlEmployees, String nodeName) {
		if (elementConfig.get(nodeName) != null) {
			Map<String, String> attrMap = elementConfig.get(nodeName);
			for (Map.Entry<String, String> entry : attrMap.entrySet()) {
				xmlEmployees.addAttribute(entry.getKey(), entry.getValue());
			}
		}
	}

	/**
	 * 初始化默认属性配置信息
	 */
	private void initDefaultElementConfig() {
		Map<String, String> attrMap = new HashMap<String, String>();
		// attrMap.put("caption", "caption");
		// attrMap.put("subcaption", "subcaption");
		// attrMap.put("XAxisName", "次数");
		attrMap.put("PYAxisName", "次数");
		attrMap.put("SYAxisName", "时长");
		attrMap.put("palette", "2");
		attrMap.put("animation", "1");
		attrMap.put("formatNumberScale", "0");
		// attrMap.put("numberPrefix", "$");
		attrMap.put("showValues", "0");
		attrMap.put("showAboutMenuItem", "0");
		attrMap.put("numDivLines", "4");
		attrMap.put("legendPosition", "BOTTOM");
		attrMap.put("exportEnabled", "1");
		attrMap.put("exportAtClient", "0");
		attrMap.put("exportFormats", "PNG=导出Excel");
		attrMap.put("exportHandler", "");
		elementConfig.put(XML_CHART, attrMap);
	}

}
