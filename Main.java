package demo_jdbc;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		boolean running =true;
		
		
		
		while(running) {
		System.out.println("/n==================STUDENT MANAGEMENT SYSYTEM===/n");
		System.out.println("1. register a Student");
		System.out.println("2. viewall a Student");
		System.out.println("3. update a Student");
		System.out.println("4. delete a Student");
		System.out.println("5. exit");

		 int choice=sc.nextInt();
		 sc.nextLine();
		 
		 switch(choice) {
		 
		 case 1:
			 DBOperation.insertStudent(sc);
			 break;
		 case 2:
			 DBOperation.viewAllStudent();
			 break;
		 case 3:
			 DBOperation.updateStudent(sc);
			 break;
		 case 4:
			 DBOperation.deleteStudent(sc);
			 break;
		 case 5:
			 running=false;
			 System.out.println("EXITING APPLICATION....");
			 break;
	     default:
	    	 System.out.println("invalid choice");
	    	 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 sc.close();
		 }

		
		}
		
		
		
		
		
		
		
	}

}
