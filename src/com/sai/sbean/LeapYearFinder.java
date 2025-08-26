package com.sai.sbean;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("lyf")
public class LeapYearFinder 
{
	@Autowired
	@Qualifier("lDate04")
	private LocalDate lDate;  // Has - A - Relation
	@Autowired
	private LocalTime lTime;
	public LeapYearFinder()
	{
		System.out.println("0 - param constructor");
	}
	
	public String checkingAYearIsLeapYear(String user)
	{
		int year = lDate.getYear();
		System.out.println(year);
		if(year%4==0 && year%100!=0 ||(year%400==0))
			return user+" current year is leap year";
		else
			return user+" current year is not a leap year";
	}
}
