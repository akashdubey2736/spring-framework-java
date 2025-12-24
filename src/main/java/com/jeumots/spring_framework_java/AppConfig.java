package com.jeumots.spring_framework_java;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {
	
	@Bean(name="student")
	@Scope("prototype")
	public Student student(@Autowired @Qualifier("lap") Computer comp) {
		Student obj=new Student();
		obj.setRollNo(101);
		obj.setAge(18);
		obj.setsName("David");
		obj.setComp(comp);
		return obj;
	}
	
	@Bean(name="otherStudent")
	public Student otherStudent(@Autowired Computer comp) {
		Student obj=new Student();
		obj.setRollNo(102);
		obj.setAge(20);
		obj.setsName("John");
		obj.setComp(comp);
		return obj;
	}
	
	@Bean(name="constructStudent")
	public Student constructStudent(Computer comp) {
		Student obj=new Student(103,"Maggi",25,comp);
		return obj;
	}
	
	
	@Bean(name="lap")
	public Computer lap() {
		return new Laptop();
	}
	
	@Bean(name="desk")
	@Primary
	public Computer desk() {
		return new Desktop();
	}

}
