package com.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.employee.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee , Long> {

	@Query(value="select * from emp where id=?1",nativeQuery = true)
	public Employee EmployeeById(Long id); 
		
	@Modifying
	@Transactional
	@Query(value="update Employee set name = ?2 where id = ?1" ,nativeQuery = true)
	public int updateEmployeeName(Long id ,String name); 
	
	
	
	@Modifying
	@Transactional
	@Query(value="update Employee set mobileno= ?2 where id=?1",nativeQuery = true)
	public int updateEmployeeMobile(Long id,String mobile);
	
	
	@Modifying
	@Transactional
	@Query(value="update Employee set email= ?2 where id=?1",nativeQuery = true)
	public int updateEmployeeEmail(Long id,String email);
	
	
	@Modifying
	@Transactional
	@Query(value="update Employee set year=?2 where id=?1",nativeQuery = true)
	public int updateEmployeeYear(Long id,String year);
	
	
	@Modifying
	@Transactional
	@Query(value="update Employee set salary= ?2 where id=?1", nativeQuery =true)
	public int updateEmployeeSalary(Long id ,String salary);

	
	@Modifying
	@Transactional
	@Query(value="update Employee set dateofbirth=?2 where id=?1",nativeQuery = true)
	public int updatedateofbirth(Long id, String dateofbirth);
	
	
	
   @Query(value = "delete from employee where id = ?1",nativeQuery = true)
	public int deleteEpmloyee(Long id);

	
}
