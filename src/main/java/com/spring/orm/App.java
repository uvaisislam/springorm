package com.spring.orm;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entities.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Program Start" );
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
        
        // INSERT
		/*
		 * Student student = new Student(5, "Aman", "Banglore"); int result =
		 * studentDao.insert(student); System.out.println(result);
		 */
        
        // READ
		/*
		 * Student student = studentDao.getStudent(2); System.out.println(student);
		 */
        
        // READ ALL
		/*
		 * List<Student> students = studentDao.getAllStudent(); for(Student student :
		 * students) { System.out.println(student); }
		 */
        
        // DELETE
        //studentDao.delete(2);
        
        // UPDATE
        Student student = new Student(4, "Mohit", "Hyderabad");
        studentDao.update(student);
        System.out.println("Updated student");
        
    }
}
