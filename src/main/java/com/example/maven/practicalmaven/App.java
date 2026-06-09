package com.example.maven.practicalmaven;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.maven.practicalmaven.beans.Student;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("applicationcontext.xml");
        
        Student s=(Student)context.getBean("student");
        s.display();
    }
}
