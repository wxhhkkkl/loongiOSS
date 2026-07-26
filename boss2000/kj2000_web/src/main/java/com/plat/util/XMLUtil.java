package com.plat.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

import com.plat.model.helper.Attribute;

public class XMLUtil {  
    private static String HEAD = "<?xml version=\"1.0\" encoding=\"utf-8\"?>";  
    private String name;  
    private Object value;  
    private List<Attribute> attributes;  
    private List<XMLUtil> subXmlObjects;  
 
    /**  
     * 根据name构造XmlObject  
     * @param name 生成xml时标签名，如name="html"，则生成xml为<html/> 
     */  
    public XMLUtil(String name) {  
        this.name = name;  
    }  
 
    /**  
     * 获得当前对象的名称  
     * @return 返回当前对象的名称  
     */  
    public final String getName() {  
        return name;  
    }  
 
    /**  
     * 设置当前对象的名称  
     * @param name 给定名称  
     */  
    public final void setName(String name) {  
        this.name = name;  
    }  
 
    /**  
     * 获得当前对象的值  
     * @return 返回当前对象的值  
     */  
    public final Object getValue() {  
        return value;  
    }  
 
    /**  
     * 设置当前对象的值  
     * @param value 给定值  
     */  
    public final void setValue(Object value) {  
        this.value = value;  
    }  
    
    
    public List<Attribute> getAttributes() {
		return attributes;
	}

	public void setAttributes(List<Attribute> attributes) {
		this.attributes = attributes;
	}

	public List<XMLUtil> getSubXmlObjects() {
		return subXmlObjects;
	}

	public void setSubXmlObjects(List<XMLUtil> subXmlObjects) {
		this.subXmlObjects = subXmlObjects;
	}

	/**  
     * 为当前XmlObject添加属性  
     * @param name 属性名  
     * @param value 属性值  
     */  
    public final void setAttribute(String name, Object value) {  
        if (attributes == null) {  
            attributes = new ArrayList<Attribute>();  
        }  
        Attribute attribute = null;  
        for (Attribute att : attributes) {  
            if (name.equalsIgnoreCase(att.getName())) {  
            	attribute = att;  
                break;  
            }  
        }  
        if (attribute == null) {  
            attribute = new Attribute(name, value);  
            attributes.add(attribute);  
        } else {  
            attribute.setValue(value);  
        }  
    }  
 
    /**  
     * 根据属性名称获得当前XmlObject对象的属性值  
     * @param name 属性名称  
     * @return 属性值  
     */  
    public final Object getAttributeValue(String name) {  
        return getAttributeValue(name, null);  
    }  
 
    /**  
     * 根据属性名称获得当前XmlObject对象的属性值  
     * @param name 属性名称  
     * @param defaultValue 默认值  
     * @return 若属性存在，则返回属性值，否则返回默认值  
     */  
    public final Object getAttributeValue(String name, Object defaultValue) {  
        Attribute attribute = null;  
        for (Attribute att : attributes) {  
            if (name.equalsIgnoreCase(att.getName())) {  
            	attribute = att;  
                break;  
            }  
        }  
        if (attribute == null) {  
            return defaultValue;  
        } else {  
            return attribute.getValue();  
        }  
    }  
 
    /**  
     * 为当前XmlObject对象添加子XmlObject对象  
     * @param xmlObject 给定XmlObject对象  
     */  
    public final void addSubXmlObject(XMLUtil xmlObject) {  
        if (subXmlObjects == null) {  
            subXmlObjects = new ArrayList<XMLUtil>();  
        }  
        subXmlObjects.add(xmlObject);  
    }  
 
    /**  
     * 构造当前对象的压缩XML字符串  
     *   
     * @return XML字符串  
     */  
    public final String toCompactXml() {  
        return HEAD + getNoHeadXml("", "");  
    }  
 
    /**  
     * 根据格式化留白("\t")和默认的行分隔符("\t")构造当前对象的XML字符串  
     *   
     * @return XML字符串  
     */  
    public String toFormatXml() {  
        return toFormatXml("\t");  
    }  
 
    /**  
     * 根据格式化留白和默认的行分隔符构("\n")造当前对象的XML字符串  
     *   
     * @param blank  
     *            格式化留白  
     * @return XML字符串  
     */  
    protected final String toFormatXml(String blank) {  
        return HEAD + "\n" + getNoHeadXml(blank, "\n");  
    }  
 
    /**  
     * 根据格式化留白和行分隔符构造当前对象的无头的XML字符串  
     *   
     * @param blank  
     *            格式化留白  
     * @param split  
     *            行分隔符  
     * @return 无头的XML字符串  
     */  
    protected final String getNoHeadXml(String blank, String split) {  
        return getNoHeadXml(blank, split, 0);  
    }  
 
    private final String getNoHeadXml(String blank, String split, int count) {  
        String blanks = "";  
        for (int i = 0; i < count; i++) {  
            blanks += blank;  
        }  
        StringBuffer sb = new StringBuffer();  
        sb.append(blanks + "<" + name);  
        if (attributes != null) {  
            Iterator<Attribute> iterator = attributes.iterator();  
            while (iterator.hasNext()) {  
                Attribute attribute = iterator.next();  
                sb.append(" " + attribute.getName() + "=\""  
                        + attribute.getValue() + "\"");  
            }  
        }  
        if (subXmlObjects == null) {  
            if (value == null) {  
                sb.append("/>" + split);  
            } else {  
                sb.append(">");  
                sb.append(value);  
                sb.append("</" + name + ">" + split);  
            }  
        } else {  
            sb.append(">" + split);  
            Iterator<XMLUtil> iterator = subXmlObjects.iterator();  
            count += 1;  
            while (iterator.hasNext()) {  
            	XMLUtil xmlObject = iterator.next();  
                sb.append(xmlObject.getNoHeadXml(blank, split, count));  
            }  
            sb.append(blanks + "</" + name + ">" + split);  
        }   
        return sb.toString();  
    }
    
    public boolean createXMLFile(String fileName) {
        boolean rtn = false;
        // 使用DocumentHelper.createDocument方法建立一个文档实例
        Document document = DocumentHelper.createDocument();
        // 使用addElement方法方法创建根元素
        Element catalogElement = document.addElement("catalog");
        // 使用addComment方法方法向catalog元素添加注释
        catalogElement.addComment("An XML cataog");
        // 使用addProcessInstruction向catalog元素增加处理指令
        catalogElement.addProcessingInstruction("target", "text");

        // 使用addElement方法向catalog元素添加journal子元素
        Element journalElement = catalogElement.addElement("journal");
        // 使用addAttribute方法向journal元素添加title和publisher属性
        journalElement.addAttribute("title", "XML Zone");
        journalElement.addAttribute("publisher", "Willpower Co");

        // 使用addElement方法向journal元素添加article子元素
        Element articleElement = journalElement.addElement("article");
        // 使用addAttribute方法向article元素添加level和date属性
        articleElement.addAttribute("level", "Intermediate");
        articleElement.addAttribute("date", "July-2006");

        // 使用addElement方法向article元素添加title子元素
        Element titleElement = articleElement.addElement("title");
        // 使用setText方法设置title子元素的值
        titleElement.setText("Dom4j Create XML Schema");

        // 使用addElement方法向article元素添加authorElement子元素
        Element authorElement = articleElement.addElement("author");

        // 使用addElement方法向author元素添加firstName子元素
        Element firstName = authorElement.addElement("fistname");
        // 使用setText方法设置firstName子元素的值
        firstName.setText("Yi");

        // 使用addElement方法向author元素添加lastname子元素
        Element lastName = authorElement.addElement("lastname");
        // 使用setText方法设置lastName子元素的值
        lastName.setText("Qiao");

        XMLWriter output;
        //输出格式化
        OutputFormat format = OutputFormat.createPrettyPrint();
        format.setEncoding("");
        format.setLineSeparator("\r\n");
//        try {
//            output = new XMLWriter(new FileWriter(fileName), format);
//            output.write(document);
//            output.close();
//            rtn = true;
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

        return rtn;
    }
}
