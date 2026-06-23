package com.ems;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.ems.repository.EmployeeRepository;
import com.ems.service.EmployeeService;

public class EmployeeServiceTest {
	@Mock
	private EmployeeRepository repository;

	@InjectMocks
	private EmployeeService service;
	
	public EmployeeServiceTest() {
	    MockitoAnnotations.openMocks(this);
	}
}
