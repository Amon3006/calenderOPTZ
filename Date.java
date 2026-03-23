// package com.calender;

public class Date {
	int day;
	int month;
	int year;
	boolean isLeapYear;
	int [] DaysOfmonths = {0,31,28,31,30,31,30,31,31,30,31,30,31}; 
	
	
	private void checkLeapYear(){
		if(year%4 == 0) {
			if(year%100 == 0) {
				if(year%400 ==0) {
					DaysOfmonths[2] = 29;
					isLeapYear=true;
				}
				else {
					DaysOfmonths[2] = 28;
					isLeapYear=false;
				}
			}
			else {
				DaysOfmonths[2] = 29;
				isLeapYear=true;
			}
			
		}else {
			DaysOfmonths[2] = 28;
			isLeapYear=false;
		}
	}

	
	private int validateDay(int day) {
		if(day<0 || day>31) {
			return 1;
		}
		return day;
	}
	
	private int validateMonth(int month) {
		if(month<0 || month>12) {
			return 1;
		}
		return month;
	}
	
	private int validateYear(int year) {
		if(year<1800 || year>3001) {
			return 1;
		}
		return year;
	}
	
	
	Date(){}
	Date(int day, int month,int year){
		this.day = validateDay(day);
		this.month = validateMonth(month);
		this.year = validateYear(year);	
		checkLeapYear();
	}
	
	
	public void setDate(int day, int month,int year){
		this.day = validateDay(day);
		this.month = validateMonth(month);
		this.year = validateYear(year);	
		checkLeapYear();
	}
	
	public void addDays(int days){
		while(days>365) {
			if(isLeapYear) {
				days -= 366;
			}
			else {
				days -=365;
			}
			year++;
			checkLeapYear();
		}
		
	
		while((days+day)>DaysOfmonths[month]){
			days -= DaysOfmonths[month++];
			if(month>12) {
				month = 1;
				year ++;
				checkLeapYear();
			}
		}
		
		this.day+=days;
	}
	
	
	public void addMonths(int months1){
		int daysToAdd =0;
		// bug can be here
		int tempMonth = month;
		while(months1-- > 0) {
			daysToAdd += DaysOfmonths[tempMonth++];		
			if(tempMonth>12) {
				tempMonth = 1;
		}
	}
		addDays(daysToAdd);
	}



	public void addYears(int years){
		year+= years;
		checkLeapYear();
	}

	public boolean isEqualDate(Date d){
		if(this.day == d.day && this.month == d.month && this.year == d.year) 
				return true;
		
		return false;
	}


	public int getDay() {
		return day;
	}


	public int getMonth() {
		return month;
	}


	public int getYear() {
		return year;
	}
	
}
