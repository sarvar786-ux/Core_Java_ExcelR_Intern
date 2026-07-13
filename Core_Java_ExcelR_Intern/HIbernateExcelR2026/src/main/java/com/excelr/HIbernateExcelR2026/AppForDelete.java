package com.excelr.ExcelRMay2026BatchHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.excelr.ExcelRMay2026BatchHibernate.entity.Student;

public class AppForDelete   //Insert
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure();		//default consider "hibernate.cfg.xml"
    	SessionFactory factory=cfg.buildSessionFactory();
    	    	
    
    	Session session1=factory.openSession();
    	Transaction tx=session1.beginTransaction();//DML operations
    	
    	Student stud1=session1.get(Student.class, 2);
    	stud1.setSname("Thomas");
    	tx.commit();
    	
    	
    	
    	session1.close();
    	factory.close();

    }
}