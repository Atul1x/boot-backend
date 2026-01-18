package com.example.crudEmp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.crudEmp.Entity.EmpRegisterModel;
import com.example.crudEmp.Service.EmpService;

import jakarta.validation.Valid;

@RestController
public class RegisterContoller {

	@Autowired
	private EmpService empService;

	private RegisterContoller registerContoller;

	public RegisterContoller() {
		// TODO Auto-generated constructor stub
		super();
	}

	public RegisterContoller(EmpService empService) {
		this.empService = empService;
	}

	@PostMapping("/register")
	public ResponseEntity<String> registerUserInfo(@RequestBody @Valid EmpRegisterModel empRegisterModel){
		String sRegisterName =  empRegisterModel.getName();
		String sRegisterPassword =  empRegisterModel.getPassword();
		String sRegisterAge =  empRegisterModel.getAge();
		Enum<?> sRegisterRole =  empRegisterModel.getRole();
		
		boolean isEmployeeRegistered = empService.registerEmp(sRegisterName, sRegisterPassword, sRegisterAge, sRegisterRole);
	        return (isEmployeeRegistered) ? ResponseEntity.status(HttpStatus.CREATED).body("Resource created successfully") :
	        								ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something want wrong");
	    
	}

}
