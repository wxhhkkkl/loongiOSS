package com.plat.common.interceptor;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
/**
 * 全局jsp页面过滤器，不需要过滤的页面在web.xml里配置
 * @author juqifei
 *
 */
public class SessionFilter implements Filter {
	
	private FilterConfig config = null;

	private ServletContext context;

	private String noCheckJsp;


	@Override
	public void destroy() {
		// TODO Auto-generated method stub

	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response,
			FilterChain chain) throws IOException, ServletException {
		 
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;
		HttpSession session = req.getSession(true);
		String username = (String) session.getAttribute("username");

		String url = req.getRequestURI();
		String path = req.getContextPath();
		String basePath = req.getScheme()+"://"+req.getServerName()+":"+req.getServerPort()+path+"/";
		url = url.substring(url.lastIndexOf("/") + 1);
		if (noCheckJsp.indexOf(url) != -1) {
			chain.doFilter(request, response);
			return;
		}
		if ((username == null || "".equals(username))) {
			//确保在iframe中也能正确跳转到登录页面
			// req.getRequestDispatcher("error.jsp").forward(req, res);
			res.getWriter().write("<script type='text/javascript'>window.parent.location='"+basePath+"index.jsp'</script>");
		}else {
			chain.doFilter(request, response);
		}

	}

	@Override
	public void init(FilterConfig config) throws ServletException {
		
		this.config = config;
		context = config.getServletContext();
		noCheckJsp = config.getInitParameter("noCheckJsp");
           
	}

}
