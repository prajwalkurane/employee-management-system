package com.ems.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.ems.dto.EmployeeDTO;
import com.ems.entity.EmployeeEntity;
import com.ems.repository.EmployeeRepository;

class EmployeeServiceTest {

    @Test
    void shouldMapEmployeeEntityToDto() {
        EmployeeRepository repository = Mockito.mock(EmployeeRepository.class);
        EmployeeService service = new EmployeeService(repository);

        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(1L);
        employee.setFirstName("Asha");
        employee.setLastName("Patel");
        employee.setEmail("asha@example.com");
        employee.setDesignation("Manager");
        employee.setSalary(120000.0);
        employee.setDepartment("HR");
        employee.setPhone("9876543210");
        employee.setStatus("ACTIVE");

        when(repository.findAll()).thenReturn(List.of(employee));

        List<EmployeeDTO> result = service.getAllEmployees();

        assertEquals(1, result.size());
        assertEquals("Asha", result.get(0).getFirstName());
        assertEquals("HR", result.get(0).getDepartment());
    }

    @Test
    void shouldReturnEmployeeById() {
        EmployeeRepository repository = Mockito.mock(EmployeeRepository.class);
        EmployeeService service = new EmployeeService(repository);

        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(2L);
        employee.setFirstName("Ravi");
        employee.setLastName("Sharma");
        employee.setEmail("ravi@example.com");
        employee.setDesignation("Developer");
        employee.setSalary(90000.0);
        employee.setDepartment("Engineering");
        employee.setPhone("9123456780");
        employee.setStatus("ACTIVE");

        when(repository.findById(2L)).thenReturn(Optional.of(employee));

        EmployeeDTO result = service.getEmployeeById(2L);

        assertEquals("Ravi", result.getFirstName());
        assertEquals("Engineering", result.getDepartment());
    }
}
