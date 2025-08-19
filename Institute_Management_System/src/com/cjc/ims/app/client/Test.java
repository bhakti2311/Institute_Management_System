package com.cjc.ims.app.client;

import java.util.Scanner;

import com.cjc.ims.app.serviceimpl.karvenagar;

public class Test {
	public static void main(String[] args) {
		
		karvenagar k = new karvenagar();
		
		Scanner sc = new Scanner(System.in);
		do {
		System.out.println("---------------------"
				+ "\nEnter 1 For Add Course\n"
				+ "Enter 2 For View Course\n"
				+ "Enter 3 For Add Faculty\n"
				+ "Enter 4 For View Faculty\n"
				+ "Enter 5 For Add Batch\n"
				+ "Enter 6 For View Batch\n"
				+ "Enter 7 For Add Student\n"
				+ "Enter 8 For View Student\n"
				+ "Enter 9 For Exit");
		
		
		int ch = sc.nextInt();
		
		
		
		if(ch == 1)
		{
			k.addCourse();
		}
		else if(ch == 2)
		{
			k.viewCourse();
		}
		else if(ch == 3)
		{
			k.addFaculty();
		}
		else if (ch == 4)
		{
			k.viewFaculty();
		}
		else if(ch == 5)
		{
			k.addBatch();
		}
		else if(ch == 6)
		{
			k.viewBatch();
		}
		else if(ch == 7)
		{
			k.addStudent();
		}
		else if (ch == 8)
		{
			k.viewStudent();
		}
		else
		{
			return;
		}
		
		}while(true);
	}
}
