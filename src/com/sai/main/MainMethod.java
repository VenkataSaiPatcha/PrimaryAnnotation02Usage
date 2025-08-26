package com.sai.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbean.LeapYearFinder;

public class MainMethod 
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class); 
		// Ioc container created and AppConfig class loaded inside an ioc container and object also created
		
		LeapYearFinder message= ctx.getBean(LeapYearFinder.class);
		String leapyearChecking= message.checkingAYearIsLeapYear("sai");
		System.out.println(leapyearChecking);
		
	}

}
