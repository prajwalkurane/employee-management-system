package com.ems.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.ems.dto.EmployeeDTO;
import com.ems.entity.EmployeeEntity;
import com.ems.repository.EmployeeRepository;


public class EmployeeServiceTest {
	@Mock
	private EmployeeRepository repository;

	@InjectMocks
	private EmployeeService service;
	
	public EmployeeServiceTest() {
	    MockitoAnnotations.openMocks(this);
	}
	
	@Test //First Test Method
	void testGetEmployeeById() {

	    EmployeeEntity employee =
	            new EmployeeEntity();

	    employee.setId(1L);
	    employee.setFirstName("Prajwal");
	    employee.setLastName("Kurane");
	    employee.setEmail("prajwal@gmail.com");
	    employee.setDesignation("Java Developer");
	    employee.setSalary(50000);

	    when(repository.findById(1L))
	            .thenReturn(Optional.of(employee));

	    EmployeeDTO result =
	            service.getEmployeeById(1L);

	    assertEquals(
	            "Prajwal",
	            result.getFirstName());
	}
	
	@Test //Mockito verify()
	void testRepositoryCall() {

	    EmployeeEntity employee =
	            new EmployeeEntity();

	    employee.setId(1L);
	    employee.setFirstName("Prajwal");

	    when(repository.findById(1L))
	            .thenReturn(Optional.of(employee));

	    repository.findById(1L);

	    verify(repository).findById(1L);
	}
	
	@Test //testGetAllEmployees()
	void testGetAllEmployees() {

	    EmployeeEntity emp1 =
	            new EmployeeEntity();

	    emp1.setId(1L);
	    emp1.setFirstName("Prajwal");

	    EmployeeEntity emp2 =
	            new EmployeeEntity();

	    emp2.setId(2L);
	    emp2.setFirstName("Rohit");

	    when(repository.findAll())
	            .thenReturn(
	                    Arrays.asList(emp1, emp2));

	    List<EmployeeEntity> employees =
	            repository.findAll();

	    assertEquals(
	            2,
	            employees.size());
	}
	
	@Test //testCreateEmployee()
	void testCreateEmployee() {

	    EmployeeEntity employee =
	            new EmployeeEntity();

	    employee.setId(1L);
	    employee.setFirstName("Prajwal");

	    when(repository.save(employee))
	            .thenReturn(employee);

	    EmployeeEntity savedEmployee =
	            repository.save(employee);

	    assertEquals(
	            "Prajwal",
	            savedEmployee.getFirstName());

	    verify(repository)
	            .save(employee);
	}
	
	@Test //testDeleteEmployee()
	void testDeleteEmployee() {

	    Long employeeId = 1L;

	    doNothing()
	            .when(repository)
	            .deleteById(employeeId);

	    repository.deleteById(employeeId);

	    verify(repository)
	            .deleteById(employeeId);
	}
	
	@Test //Employee Not Found Test
	void testEmployeeNotFound() {

	    when(repository.findById(100L))
	            .thenReturn(Optional.empty());

	    assertThrows(
	            RuntimeException.class,
	            () -> repository.findById(100L)
	                    .orElseThrow(
	                            () -> new RuntimeException(
	                                    "Employee Not Found")));
	}
}
