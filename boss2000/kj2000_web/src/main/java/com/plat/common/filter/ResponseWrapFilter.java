package com.plat.common.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletResponse;

/**
 * @author MinXing
 * 
 */
public class ResponseWrapFilter implements Filter {

	@Override
	public void destroy() {
		
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		ResponseWrap responseWrap = new ResponseWrap((HttpServletResponse)response);
		responseWrap.setCharacterEncoding("utf-8");
		responseWrap.setWriter(new PrintWriterWrap(response.getWriter()));
		responseWrap.reset();
		chain.doFilter(request, responseWrap);
	}

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
	//	System.out.println("fuck!");
	}
	
}