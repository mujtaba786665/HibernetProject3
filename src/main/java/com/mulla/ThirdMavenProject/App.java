package com.mulla.ThirdMavenProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
  public static void main(String[] args) {
	  Scanner scan = new Scanner(System.in);
    //Steps to acheive the hibernate
	  Configuration configuration = new Configuration();
	  configuration.configure("hibernate.cfg.xml");
	  SessionFactory factory = configuration.buildSessionFactory();
	  Session session = factory.openSession();
	  Transaction transaction = session.beginTransaction();
	  Employee emp = session.get(Employee.class, scan.nextInt());
	  if(emp!=null) {
		  session.remove(emp);
		  System.out.println("Deleted Succesfully");
	  }
	  else {
		  System.out.println("No element is found");
	  }
	  transaction.commit();
	  session.close();
	  factory.close();
	  scan.close();
  }
}
