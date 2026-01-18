package com.example.crudEmp.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.crudEmp.Entity.EmpLoginModel;
import com.example.crudEmp.Service.EmpService;

import jakarta.validation.Valid;

@RestController
public class LoginController {

	private static final Logger log = LoggerFactory.getLogger(LoginController.class);

	@Autowired
	private EmpService empService;

	private EmpLoginModel empLoginModel;

	public LoginController() {
		// TODO Auto-generated constructor stub
	}

	LoginController(EmpService empService) {
		this.empService = empService;
	}

	public LoginController(EmpLoginModel empLoginModel) {
		this.empLoginModel = empLoginModel;
	}

	@GetMapping("/home")
	public String homeCall() {
		return "Home page";
	}

	@PostMapping("/login")
	public String userLogin(@Valid @RequestBody EmpLoginModel empLoginModel) {

		boolean bEmplLogin = empService.authenticate(empLoginModel.getEmpId(), empLoginModel.getPassword());
		log.debug("userLogin method called from controller");
		if (bEmplLogin) {
			log.debug("userLogin method called from controller with Login successful");
			return "Login successful";
		}
		return "Login failed";

	}

}
