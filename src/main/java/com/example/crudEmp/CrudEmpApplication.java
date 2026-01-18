package com.example.crudEmp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudEmpApplication {

	private static String serverPort;

	@Value("${server.port:8081}")
	public void setServerPort(String port) {
		CrudEmpApplication.serverPort = port;
	}

	public static void printPort() {
		System.out.println("hello from server running at " + serverPort);
	}

	public static void main(String[] args) {
		SpringApplication.run(CrudEmpApplication.class, args);
		printPort();
	}

}
