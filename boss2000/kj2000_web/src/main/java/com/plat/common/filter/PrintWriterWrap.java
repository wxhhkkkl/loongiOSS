package com.plat.common.filter;

import java.io.PrintWriter;
import java.io.Writer;

public class PrintWriterWrap extends PrintWriter {

	private String content;

	public PrintWriterWrap( Writer out) {
		super(out);
		content = null;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void write(String s) {
		this.setContent(s);
	//	response.reset();
		super.write(s);
	}

}
