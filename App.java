// package com.calender;



public class App {
	

static void display (Date d1) {
	System.out.println("==================Current Date=============");
	System.out.println("  \t\t "+d1.getDay()+"/"+d1.getMonth()+"/"+d1.getYear());
	System.out.println("============================================");
}
	
	
	public static void main(String [] args) {
		Date d1 = new Date();
		int choice;
		do {
			System.out.println("Enter Choice:\r\n"
					+ "Press 1 to set Date\r\n"
					+ "Press 2 to Add Days\r\n"
					+ "Press 3 to Add Months\r\n"
					+ "Press 4 to Add Years\r\n"
					+ "Press 5 to compare dates\r\n"
					+ "Press 6 to exit");
			
			choice = ConsoleInput.getInt();
			
			switch(choice) {
			case 1:
				int day, month, year;
				System.out.println("enter day");
				day = ConsoleInput.getInt();
				System.out.println("enter month");
				month = ConsoleInput.getInt();
				System.out.println("enter enter year");
				year = ConsoleInput.getInt();
				
				d1.setDate(day, month, year);
				
				display(d1);
				break;
			case 2:
				System.out.println("enter days to add");
				day = ConsoleInput.getInt();
				d1.addDays(day);
				display(d1);
				break ;
				
			case 3:
				System.out.println("enter months to add");
				month = ConsoleInput.getInt();
				d1.addMonths(month);
				display(d1);
				break ;
			case 4:
				System.out.println("enter months to add");
				year = ConsoleInput.getInt();
				d1.addYears(year);
				display(d1);
				break ;
			case 5:
				System.out.println("enter day of new date");
				day = ConsoleInput.getInt();
				System.out.println("enter month of new date");
				month = ConsoleInput.getInt();
				System.out.println("enter enter year of new date");
				year = ConsoleInput.getInt();
				
				Date d2 =  new Date(day,month,year);
				if(d1.isEqualDate(d2)) System.out.println("both dates are equal");
				else System.out.println("both dates are Unequal");
				break;

			case 6:
				System.out.println("Sayonara! Yoiichinichiwo");
				break;
			
			}
		} while(choice != 6);
		
		
		
	}
}
