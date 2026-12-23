package com.example.first_week;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.first_week")
public class FirstWeekApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstWeekApplication.class, args);
	}

}
