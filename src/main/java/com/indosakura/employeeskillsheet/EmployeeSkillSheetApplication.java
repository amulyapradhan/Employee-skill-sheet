package com.indosakura.employeeskillsheet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableScheduling;
//
//@SpringBootApplication
//public class EmployeeSkillSheetApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(EmployeeSkillSheetApplication.class, args);
//	}
//
//}
@SpringBootApplication
@EnableScheduling
public class EmployeeSkillSheetApplication extends SpringBootServletInitializer{

	public static void main(String[] args) {
		SpringApplication.run(EmployeeSkillSheetApplication.class, args);
	}

}