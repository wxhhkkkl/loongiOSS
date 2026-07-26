package com.kangjia.modules.ngalain.aop;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.fastjson.JSON;
import com.kangjia.common.util.IPUtils;

import lombok.extern.slf4j.Slf4j;;


// 暂时注释掉，提高系统性能
@Aspect   //定义一个切面
@Component
@Slf4j
public class LogRecordAspect {
	ThreadLocal<Long> startTime = new ThreadLocal<>();
    // 定义切点Pointcut
	@Pointcut("execution(public * com.kangjia.modules.*.*.*Controller.*(..))")
    public void pointcut() {
		log.info("初始化切面");
    }

    @Around("pointcut()")
    public Object doAround(ProceedingJoinPoint pjp) throws Throwable {
        RequestAttributes ra = RequestContextHolder.getRequestAttributes();
        ServletRequestAttributes sra = (ServletRequestAttributes) ra;
        HttpServletRequest request = sra.getRequest();

        String url = request.getRequestURL().toString();
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String queryString = request.getQueryString();
        log.info("请求开始, 各个参数, url: {}, method: {}, uri: {}, params: {}", url, method, uri, queryString);

        // result的值就是被拦截方法的返回值
        Object result = pjp.proceed();

        log.info("请求结束，controller的返回值是 " + result);
        return result;
    }
    
    @Before("pointcut()")
    public void beforeExeApi(JoinPoint joinPoint) {
    	startTime.set(System.currentTimeMillis());
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = servletRequestAttributes.getRequest();
        // ip
        String ip = IPUtils.getIpAddr(request);
        // 请求方式
        String httpMethod = request.getMethod();
        //header附带参数
        String header = getHeaders(request);
        // url附带的参数
        String urlParam = getUrlParam(request);
        // body 参数
        String bodyParam = "";
        if (httpMethod.equals("POST") && joinPoint.getArgs()!=null) {
//        	  for (int i = 0; i < joinPoint.getArgs().length; i++) {
//        		  bodyParam = JSON.toJSONString(joinPoint.getArgs()[i]);
//        	  }
        	Object[] args = joinPoint.getArgs();
            Stream<?> stream =  Arrays.asList(args).stream();
            List<Object> logArgs = stream
                    .filter(arg -> (!(arg instanceof HttpServletRequest) && !(arg instanceof HttpServletResponse) && !(arg instanceof MultipartFile)))
                    .collect(Collectors.toList());
            bodyParam = JSON.toJSONString(logArgs);
        }
        Signature signature = joinPoint.getSignature();
        // 方法名
        String methodName = signature.getName();
        // 目标类
        String targetClass = joinPoint.getTarget().getClass().getName();
        log.info("before exe api: from:[{}], httpMethod:[{}], target:[{}], method:[{}], header:[{}], urlParam:[{}], bodyParam:[{}]",
                ip, httpMethod, targetClass, methodName,header, urlParam, bodyParam);
    }
    @AfterReturning(returning = "ret", pointcut = "pointcut()")
	public void doAfterReturning(Object ret) throws Throwable {
	// 处理完请求，返回内容
    	log.info("after exe api: RESPONSE : " + ret.toString()  +"   /n 耗时：{}",(System.currentTimeMillis() - startTime.get()));
	}
    @AfterThrowing(pointcut= "pointcut()" ,throwing="ret")
    public void doAfterThrowing(Object ret) throws Throwable {
    	// 处理完请求，返回内容
        	log.info("after exe api: Throwing : " + ret.toString()  +"   /n 耗时：{}",(System.currentTimeMillis() - startTime.get()));
    	}
    
    
    
    private String getUrlParam(HttpServletRequest request) {
        Map<String, String[]> parameterMap = request.getParameterMap();
        StringBuilder paramKv = new StringBuilder();
        StringJoiner urlParam = new StringJoiner(", ");
        for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
            for (String s : entry.getValue()) {
                paramKv.append(entry.getKey()).append("=").append(s);
            }
            urlParam.add(paramKv.toString());
            paramKv = new StringBuilder();
        }
        return urlParam.toString();
    }
    public String getHeaders(HttpServletRequest request) {
        StringBuilder paramKv = new StringBuilder();
        Enumeration<?> er = request.getHeaderNames();//获取请求头的所有name值
        String headerName;
        while(er.hasMoreElements()){
            headerName = er.nextElement().toString();
            paramKv.append(headerName).append("=").append(request.getHeader(headerName)).append(" | ");
        }
        String reString = paramKv.toString();
        if(reString.length()>3) {
        	reString = reString.substring(0, reString.length()-3);
        }
        return reString;
    }
}