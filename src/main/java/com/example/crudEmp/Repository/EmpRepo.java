package com.example.crudEmp.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.crudEmp.Entity.EmpLoginModel;

@Repository
public interface EmpRepo extends JpaRepository<EmpLoginModel, Long> {
		
	@Query(value = "SELECT * FROM EMPLOYEE_RECORDS e WHERE e.empId = :empId AND e.password = :password", nativeQuery = true)
	public EmpLoginModel findByCredentials(@Param("empId") Long empId, @Param("password") String password);
		
	@Override
	public default List<EmpLoginModel> findAll() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public default Optional<EmpLoginModel> findById(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}
	  
	@Override
	public default <S extends EmpLoginModel> S save(S entity) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public default void deleteById(Long id) {
		// TODO Auto-generated method stub
		
	}
	
	public default void updateById(Long id) {
		
	}

}
