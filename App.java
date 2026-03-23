package com.calender;



public class App {
	

static void display (Date d1) {
	System.out.println(d1.getDay()+"/"+d1.getMonth()+"/"+d1.getYear());
}
	
	
	public static void main(String [] args) {
		Date d1 = new Date();
		int choice;
		do {
			System.out.println("Enter Choice:\r\n"
					+ "1 for set Date\r\n"
					+ "2.for Add Days\r\n"
					+ "3.for Add Months\r\n"
					+ "6. to exit");
			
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
				
			
			
			}
			
			
			
			
			
		} while(choice != 6);
		
		
		
	}
}
