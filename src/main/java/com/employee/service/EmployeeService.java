package com.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	public EmployeeRepository employeeRepository;

	public Employee saveData(Employee emp) {
		return employeeRepository.save(emp);
	}
/**
 *
 * @param id
 * @return
 */
	public Optional<Employee> getDataById(Long id) {
		return employeeRepository.findById(id);
	}
/**
 * 
 * @return
 */
	public List<Employee> getDataAll() {
		return employeeRepository.findAll();
	}
	/**
	 * 
	 * @param id
	 * @return
	 */

	public Employee getEmployeeWithId(Long id) {
		return employeeRepository.EmployeeById(id);
	}
	/**
	 * 
	 * @param id
	 * @param name
	 * @return
	 */

	public int updateEmployeeName(Long id, String name) {
		return employeeRepository.updateEmployeeName(id, name);
	}

	/**
	 * 
	 * @param id
	 * @param email
	 * @return
	 */
	public int updateEmail(Long id, String email) {

		int count = employeeRepository.updateEmployeeEmail(id, email);
		return count;
	}
/**
 * 
 * @param id
 * @param mobile
 * @return
 */
	public int updateMobile(Long id, String mobile) {

		System.err.println("======updateMobile EmployeeService=============");

		int cValue = employeeRepository.updateEmployeeMobile(id, mobile);

		System.err.println("======cValue =============" + cValue);

		return cValue;
	}
/**
 * 
 * @param id
 * @param year
 * @return
 */
	public int updateYear(Long id, String year) {
		System.out.println("=======updateYear=======EmployeeService=============");

		int input = employeeRepository.updateEmployeeYear(id, year);
		System.err.println("===========input=================" + input);
		return input;
	}
/**
 * 
 * @param id
 * @param salary
 * @return
 */
	public int updateSalary(Long id, String salary) {
		System.err.println("=========updateSalary========EmployeeService==========");
		int colum = employeeRepository.updateEmployeeSalary(id, salary);

		System.out.println("======colum================" + colum);
		return colum;
	}
	
	/**
	 * 
	 * @param id
	 * @param dateofbirth
	 * @return
	 */
	public int updateDateofbirth(Long id ,String dateofbirth) {
		System.out.println("=======updateofbirth======EmployeeService=======");
		int value = employeeRepository.updatedateofbirth(id,dateofbirth);
		System.out.println("========volue========================="+value);
		return value;
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	public String deleteData(Long id) {
		System.out.println("=======delete====EmployeeService======");
	 employeeRepository.deleteById(id);
		System.out.println("=====result===========");
		
			return " employee delete successfully";
		
	}
}
	

