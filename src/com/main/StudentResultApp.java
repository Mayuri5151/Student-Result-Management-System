package com.main;

import java.util.Scanner;

public class StudentResultApp {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[] rollNumbers = new int[50];
	    String[] studentNames = new String[50];
	    double[] marks = new double[50];
	    int studentCount = 0;
	    
	    int choice = 0;
	    while(choice!=6) {
	    	System.out.println("\n====================STUDENT RESULT MANAGEMENT SYSTEM====================");
	    	System.out.println("1.Add Student");
	    	System.out.println("2.View all Students");
	    	System.out.println("3.Search student by roll number");
	    	System.out.println("4.Display result summary");
	    	System.out.println("5.Display passed students only");
	    	System.out.println("6.Exit");
	    	
	    	System.out.println("Enter your choice : ");
	    	do {
	    		System.out.println("Enter your choice (1 - 6) :");
	    		choice = sc.nextInt();
	    		
	    		if(choice < 1 || choice > 6) {
	    			System.out.println("Invalid choice! Please enter choice between (1 - 6)");
	    		}
	    	}while(choice < 1 || choice > 6);
	    	
	    	switch(choice) {
	    	
	    	
	    	
	    	case 1:
	    		if(studentCount==50) {
	    			System.out.println("Student limit reached");
		    		break;
	    		}
	    		System.out.println("Enter student roll number : ");
	    		int roll = sc.nextInt();
	    		sc.nextLine();
	    		
	    		boolean duplicate = false;
	    		
	    		for(int i=0;i<studentCount;i++) {
	    			
	    			if(rollNumbers[i]==roll) {
	    				duplicate = true;
	    				break;
	    			}
	    		}
	    		if(duplicate) {
	    			System.out.println("Roll number already exist");
	    			break;
	    		}
	    		
	    		
	    		
	    		
	    		
	    		String name;
	    		do {
	    			System.out.println("Enter student name : ");
	    			name = sc.nextLine().trim();
	    			
	    			if(name.isEmpty()) {
	    				System.out.println("Student name can not be blank!!");
	    			}
	    		}while(name.isEmpty());
	    		
	    		
	    		
	    		
	    		
	    		int studentMarks;
	    		do {
	    			System.out.println("Enter marks 0 - 100");
	    			studentMarks = sc.nextInt();
	    			
	    			if(studentMarks < 0 || studentMarks > 100) {
	    				System.out.println("Enter marks between 0 - 100 ");
	    			}
	    		}while(studentMarks < 0 || studentMarks > 100);
	    		
	    
	    		
	    		
	    		rollNumbers[studentCount]  = roll;
	    		studentNames[studentCount] = name;
	    		marks[studentCount] = studentMarks;
	    		studentCount++;
	    		
	    		System.out.println("Student added sucessfully!!");
	    		break;
	    		
	    		
	    		
	    	case 2:
	    		if(studentCount==0) {
	    			System.out.println("No student record available");
	    		}
	    		else {
	    			System.out.println("--------------All Students-----------");
	    			for(int i =0;i<studentCount;i++) {
	    				System.out.println("Roll number : " +rollNumbers[i]);
	    				System.out.println("Name :" +studentNames[i]);
	    				System.out.println("Marks : " +marks[i]);
	    			}
	    		}
	    		break;
	    	case 3:
	    		System.out.println("Enter roll number to search : ");
	    		int searchRoll = sc.nextInt();
	    		
	    		boolean found = false;
	    		for(int i = 0;i<studentCount;i++) {
	    			if(rollNumbers[i]==searchRoll) {
	    				System.out.println("Roll No. : " +rollNumbers[i]);
	    				System.out.println("Name : " +studentNames[i]);
	    				System.out.println("Marks : " +marks[i]);
	    				
	    				found = true;
	    				break;
	    			}
	    		}
	    		if(!found) {
	    			System.out.println("Student not found");
	    		}
	    		break;
	    	case 4:
	    		if(studentCount==0) {
	    			System.out.println("No student record available");
	    		}
	    		else {
	    			double totalMarks = 0;
	    			for(int i = 0;i<studentCount;i++) {
	    				totalMarks =  totalMarks + marks[i];
	    			}
	    			double averageMarks = totalMarks / studentCount;
	    			
	    			System.out.println("--------------Result Summary--------------");
	    			System.out.println("Total Students : " +studentCount);
	    			System.out.println("Total Marks : " +totalMarks);
	    			System.out.println("Average Marks : " +averageMarks);
	    		}
	    		break;
	    	case 5:
	    		Boolean passed = false;
	    		
	    		System.out.println("---------------Passed Students---------------");
	    		for(int i = 0;i<studentCount;i++) {
	    			if(marks[i]<40) {
	    				continue;
	    			}
	    			System.out.println("Roll No. : " +rollNumbers[i]);
    				System.out.println("Name : " +studentNames[i]);
    				System.out.println("Marks : " +marks[i]);
    				
    				passed = true;
	    		}
	    		if(!passed) {
	    			System.out.println("No students passed");
	    		}
	    		break;
	    	case 6:
	    		System.out.println("Thank you....");
	    		break;
	    	default:
	    		System.out.println("Invalid choice");
	    	}
	   
 	}

}
}
