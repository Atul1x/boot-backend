package com.example.crudEmp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Service;

import com.example.crudEmp.Entity.EmpLoginModel;
import com.example.crudEmp.Entity.EmpRegisterModel;
import com.example.crudEmp.Entity.Role;
import com.example.crudEmp.Repository.EmpRepo;

@Service
public class EmpService {
	
	@Autowired
	private EmpRepo empRepo;

	public Boolean authenticate(Long empId, String password) {
		if (empId != null && password != null && !password.isEmpty()) {
			EmpLoginModel emp = empRepo.findByCredentials(empId, password);
			return emp != null;
		}
		return false;
	}
	
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		http.csrf(csrf -> csrf.disable());
		return http.build();
	}
	
	public Boolean registerEmp (String sRegisterName, String sRegisterPassword, String sRegisterAge, Enum sRegisterRole) {
        Role[] sRoles = Role.values();
		if (sRoles[1]==Role.ADMIN) {
			//EmpRegisterModel empRegisterModel = empRepo.save(null);
		} else {
			return false;
		}
		
		return false;
	}

}
