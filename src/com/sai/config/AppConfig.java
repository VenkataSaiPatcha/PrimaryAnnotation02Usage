package com.sai.config;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = "com.sai")
public class AppConfig 
{
public AppConfig()
{
	System.out.println("AppConfig 0 - param constructor");
}
	
	@Bean(name = "lDate")
	//@Primary
	public LocalDate createLocalDate01()
	{
		System.out.println("AppConfig.createLocalDate01()--By name");
		return LocalDate.now();
	}
	
	@Bean(name = "lDate02")
	@Primary
	public LocalDate createLocalDate02()
	{
		System.out.println("AppConfig.createLocalDate02()---primary");
		return LocalDate.now();
	}
	
	@Bean(name = "lDate03")
	public LocalDate createLocalDate03()
	{
		System.out.println("AppConfig.createLocalDate03()");
		return LocalDate.of(2002, 7, 17);
	}
	
	@Bean(name = "lDate04")
	public LocalDate createLocalDate04()
	{
		System.out.println("AppConfig.createLocalDate04()--- Qualifier");
		return LocalDate.of(2021, 1, 25);
	}
	
	@Bean(name = "lTime")
	public LocalTime createLocalTime()
	{
		System.out.println("AppConfig.createLocalTime()");
		return LocalTime.now();
	}
}
