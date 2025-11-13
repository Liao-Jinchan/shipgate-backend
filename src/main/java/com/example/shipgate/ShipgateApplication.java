package com.example.shipgate;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.shipgate.mapper")
public class ShipgateApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShipgateApplication.class, args);
		System.out.println("====================================");
		System.out.println("🚢 西江航运平台后端启动成功！");
		System.out.println("📍 访问地址: http://localhost:8080/api");
		System.out.println("====================================");
	}
}