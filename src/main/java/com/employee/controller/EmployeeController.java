package com.employee.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	public EmployeeService employeeService;

	/**
	 * 
	 * @param emp
	 * @return
	 */
	@PostMapping("/employee")
	public Employee saveData(@RequestBody Employee emp) {
		return employeeService.saveData(emp);
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	@GetMapping("/employee/getbyId")
	public Employee getEmployee(@RequestParam("id") Long id) {
		Optional<Employee> result = employeeService.getDataById(id);
		Employee emp = null;
		if (result.isPresent()) {
			emp = result.get();

		}
		return emp;
	}

	/**
	 * 
	 * @return
	 */
	@GetMapping("/employee/all")
	public List<Employee> getDataAll() {
		List<Employee> result = employeeService.getDataAll();

		return result;
	}

	@GetMapping("/employee/id/{id}")
	public Employee getDataAll(@PathVariable("id") Long id) {
		Employee result = employeeService.getEmployeeWithId(id);
		return result;
	}

	@PutMapping("/update/name")
	public String updateName(@RequestBody Employee emp) {
		String result = null;
		Long id = emp.getId();
		String name = emp.getName();
		int count = employeeService.updateEmployeeName(id, name);
		if (count > 0) {
			result = "name update successfully";
		} else {
			result = "name not updated successfully";
		}
		return result;
	}

	@PutMapping("/update/email")
	public String updateEmail(@RequestBody Employee emp) {

		String result = "";
		Long id = emp.getId();
		String email = emp.getEmail();

		int i = employeeService.updateEmail(id, email);
		if (i > 0) {
			result = "update sucessfully";
		} else {
			result = "Not update sucessfully";
		}
		return result;
	}

	@PutMapping("/update/mobile")
	public String updateMobile(@RequestBody Employee emp) {
		System.err.println("======updateMobile EmployeeController=============");
		String output = null;
		Long id = emp.getId();
		String mob = emp.getMobileno();
		System.err.println("======id =============" + id);
		System.err.println("======mob =============" + mob);

		int count = employeeService.updateMobile(id, mob);
		System.err.println("======count =============" + count);
		if (count > 0) {
			output = "mobile update success fully";
		} else {
			output = "mobile not update success fully";
		}

		return output;
	}

	@PutMapping("/update/year")
	public String updateYear(@RequestBody Employee emp) {
		System.out.println("======updateYear========EmployeeController==========");
		String input = null;
		Long id = emp.getId();

		System.err.println("===============id================" + id);
		String year = emp.getYear();
		System.err.println("============year===================" + year);

		int value = employeeService.updateYear(id, year);
		System.err.println("==========value====================" + value);

		if (value > 0) {
			input = "year update successfully";
		} else {
			input = "year not update successfully";
		}
		return input;
	}

	@PutMapping("/update/salary")
	public String updateSalary(@RequestBody Employee emp) {
		System.err.println("===========updateSalary====================EmployeeController=========");
		String colum = null;
		Long id = emp.getId();
		String salary = emp.getSalary();
		System.out.println("==========id================" + id);
		System.out.println("=============salary===================" + salary);
		int cn = employeeService.updateSalary(id, salary);
		System.out.println("=====cn=======" + cn);
		if (cn > 0) {
			colum = "salary update successfull";
		}else {
			colum="salary not update successfull";
		}

		return colum;
	}

	@PutMapping("/update/dateofbirth")
	public String updateDateofbirth(@RequestBody Employee emp) {
		System.err.println("===========updateDateofbirth==================");
		String value =null;
		
		Long id=emp.getId();
		
		String dateofbirth=emp.getDateofbirth();
		System.err.println("=========id==========="+id);
		System.err.println("==========dateofbirth========="+dateofbirth);
		int svalue=employeeService.updateDateofbirth(id,dateofbirth);
		System.out.println("====svalue======"+svalue);
		if(svalue>0) {
			value="update dateofbirth successfully";
		}else {
			value="update not dateofbirth successfully";
					
		}
		
		return value;
	}
	
	@DeleteMapping("/delete/{id}")
	public String Delete(@PathVariable("id") Long id) {
		System.out.println("==========dalete==============");
		return employeeService.deleteData(id);
	}
}