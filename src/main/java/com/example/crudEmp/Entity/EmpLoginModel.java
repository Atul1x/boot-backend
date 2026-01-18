package com.example.crudEmp.Entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "EMPLOYEE_RECORDS")
public class EmpLoginModel {

	@Id
	@Column(name = "empId", nullable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long empId;
	
	@NotBlank(message = "Password cannot be empty")
	@Column(name = "password", nullable = false, length = 512)
	private String password;

	public EmpLoginModel() {
		super();
	}

	public EmpLoginModel(Long empId, String name, String password) {
		super();
		this.empId = empId;
		this.password = password;
	}

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "EmpModel [empId=" + empId + ", password=" + password + "]";
	}

}
