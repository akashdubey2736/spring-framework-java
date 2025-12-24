package com.jeumots.spring_framework_java;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

	public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        Student s1= (Student) context.getBean("student");
        System.out.println(s1);
        
        Student s2= (Student) context.getBean("otherStudent");
        System.out.println(s2);
        
        Student s3= (Student) context.getBean("constructStudent");
        System.out.println(s3);
        
    }

}
