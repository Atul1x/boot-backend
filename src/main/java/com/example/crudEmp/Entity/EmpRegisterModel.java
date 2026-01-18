package com.example.crudEmp.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "EMPLOYEE_RECORDS")
public class EmpRegisterModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long empId;
	
	@NotNull
	@NotBlank(message = "Name can not be empty")
	private String name;
	
	@Column(name = "password", nullable = false, length = 512)
	private String password;
	
	@Column(name = "age", nullable = false, length = 3)
	private String age;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "role", columnDefinition = "ENUM('EMPLOYEE', 'ADMIN')")
	private Role role;

	public EmpRegisterModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public EmpRegisterModel(Long empId, @NotNull @NotBlank(message = "Name can not be empty") String name,
			String password, String age, Role role) {
		super();
		this.empId = empId;
		this.name = name;
		this.password = password;
		this.age = age;
		this.role = role;
	}

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "EmpRegisterModel [empId=" + empId + ", name=" + name + ", password=" + password + ", age=" + age
				+ ", role=" + role + "]";
	}
}
