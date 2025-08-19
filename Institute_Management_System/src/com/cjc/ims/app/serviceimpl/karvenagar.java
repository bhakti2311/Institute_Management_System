package com.cjc.ims.app.serviceimpl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.cjc.ims.app.model.Batch;
import com.cjc.ims.app.model.Course;
import com.cjc.ims.app.model.Faculty;
import com.cjc.ims.app.model.Student;
import com.cjc.ims.app.servicei.Cjc;

public class karvenagar implements Cjc {
	
	Scanner sc = new Scanner(System.in);
	
	Course c = new Course();
	Faculty f = new Faculty();
	Batch b = new Batch();
	Student s = new Student();
	
	List<Course> clist = new ArrayList<>();
	List<Faculty> flist = new ArrayList<>();
	List<Batch> blist = new ArrayList<>();
	List<Student> slist = new ArrayList<>();

	@Override
	public void addCourse() {
		
		System.out.println("Enter Course Id: ");
		int id = sc.nextInt();
		
		System.out.println("Enter Couser name: ");
		String name = sc.next();
		
		c.setCid(id);
		c.setCname(name);
		
		clist.add(c);
		
	}

	@Override
	public void viewCourse() {
		
		Iterator<Course> itr = clist.iterator();
		while(itr.hasNext())
		{
			Course cour = itr.next();
			System.out.println("\n-------Course Details-----\n"
					+ "Course Id: "+cour.getCid()+"\n"
					+ "Course Name: "+cour.getCname());
		}
		
	}

	@Override
	public void addFaculty() {
		
		System.out.println("Enter Faculty Id: ");
		int id = sc.nextInt();
		
		System.out.println("Enter Faculty name: ");
		String name = sc.next();
		
		f.setFid(id);
		f.setFname(name);
		f.setCourse(c);
		
		flist.add(f);
	}

	@Override
	public void viewFaculty() {
		
		Iterator<Faculty> itr = flist.iterator();
		while(itr.hasNext())
		{
			Faculty fac = itr.next();
			System.out.println("-------Faculty Details--------\n"
					+ "Faculty Id: "+fac.getFid()+"\n"
					+ "Faculty Name: "+fac.getFname()+"\n"
					+ "Faculty Course Id: "+fac.getCourse().getCid()+"\n"
					+ "Faculty Course Name: "+fac.getCourse().getCname());
		}
		
		
	}

	@Override
	public void addBatch() {
		
		System.out.println("Enter Batch Id: ");
		int id = sc.nextInt();
		
		System.out.println("Enter Batch Name: ");
		String name = sc.next();
		
		b.setBid(id);
		b.setBname(name);
		b.setFaculty(f);
		
		blist.add(b);
	}

	@Override
	public void viewBatch() {
		
		Iterator<Batch> itr = blist.iterator();
		while(itr.hasNext())
		{
			Batch ba = itr.next();
			System.out.println("\n--------Batch Details---------\n"
					+ "Batch Id: "+ba.getBid()+"\n"
					+ "Batch Name: "+ba.getBname()+"\n"
					+ "Batch Faculty Id: "+ba.getFaculty().getFid()+"\n"
					+ "Batch Faculty Name: "+ba.getFaculty().getFname()+"\n"
					+ "Batch Cousre Id: "+ba.getFaculty().getCourse().getCid()+"\n"
					+ "Batch Course Name: "+ba.getFaculty().getCourse().getCname());
			
		}
		
	}

	@Override
	public void addStudent() {
		
		System.out.println("Enter Student Id: ");
		int id = sc.nextInt();
		
		System.out.println("Enter Studenr Name: ");
		String name = sc.next();
		
		s.setSid(id);
		s.setSname(name);
		s.setBatch(b);
		
		slist.add(s);	
	}

	@Override
	public void viewStudent() {
		
		Iterator<Student> itr = slist.iterator();
		while(itr.hasNext())
		{
			Student stu = itr.next();
			System.out.println("\n---------Student Details---------\n"
					+ "Student Id: "+stu.getSid()+"\n"
					+ "Student Name: "+stu.getSname()+"\n"
					+ "Student Batch Id: "+stu.getBatch().getBid()+"\n"
					+ "Student Batch Name: "+stu.getBatch().getBname()+"\n"
					+ "Student Faculty Id: "+stu.getBatch().getFaculty().getFid()+"\n"
					+ "Student Faculty Name: "+stu.getBatch().getFaculty().getFname()+"\n"
					+ "Student Course Id: "+stu.getBatch().getFaculty().getCourse().getCid()+"\n"
					+ "Student Course Name: "+stu.getBatch().getFaculty().getCourse().getCname());
		}
	}
	
}
