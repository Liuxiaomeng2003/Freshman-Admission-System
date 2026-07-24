package com;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.context.annotation.ImportResource;
@SpringBootApplication
@ServletComponentScan
@MapperScan("com.mapper")
//@ImportResource("classpath*:spring/spring.xml")
public class SpringBoot {
 
	public static void main(String[] args) {
		SpringApplication.run(SpringBoot.class, args);
	}
}
 
