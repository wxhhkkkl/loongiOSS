package com.plat.util.log;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class LogPointcut {
	/**
	 * action层的任意连接点。
	 */
	@Pointcut("execution (public * com.plat.action..*.*(..))")
	public void bizAction() {
	}

	/**
	 * action层get开头方法的任意连接点。
	 */
	@Pointcut("execution (public * com.plat.action..*.get*(..))")
	public void bizActionGet() {
	}

	/**
	 * action层set开头方法的任意连接点。
	 */
	@Pointcut("execution (public * com.plat.action..*.set*(..))")
	public void bizActionSet() {
	}

	/**
	 * action层find开头方法的任意连接点。
	 */
	@Pointcut("execution (public * com.plat.action..*.find*(..))")
	public void bizActionFindStart() {
	}

	/**
	 * action层query开头方法的任意连接点。
	 */
	@Pointcut("execution (public * com.plat.action..*.query*(..))")
	public void bizActionQueryStart() {
	}

	/**
	 * baseAction层的任意连接点。
	 */
	@Pointcut("execution (public * com.plat.action.BaseAction.*(..))")
	public void baseAction() {
	}

	/**
	 * platDictionaryAction层的任意连接点。
	 */
	@Pointcut("execution (public * com.plat.action.plat.PlatDictionaryAction.*(..))")
	public void platDictionaryAction() {
	}

	/**
	 * Action层标注Log注解的任意连接点。
	 */
	@Pointcut("within (com.plat.action..*) && @annotation(Log)")
	public void actionLogAnnotation() {
	}
}
