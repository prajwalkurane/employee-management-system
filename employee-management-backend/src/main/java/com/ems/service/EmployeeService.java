package com.ems.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.ems.dto.EmployeeDTO;
import com.ems.entity.EmployeeEntity;
import com.ems.exception.ResourceNotFoundException;
import com.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void deleteEmployee(Long id) {
        EmployeeEntity employee = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + id));
        repository.delete(employee);
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {
        EmployeeEntity existingEmployee = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + id));

        existingEmployee.setUpdatedAt(LocalDateTime.now());
        existingEmployee.setFirstName(dto.getFirstName());
        existingEmployee.setLastName(dto.getLastName());
        existingEmployee.setEmail(dto.getEmail());
        existingEmployee.setDesignation(dto.getDesignation());
        existingEmployee.setSalary(dto.getSalary());
        existingEmployee.setDepartment(dto.getDepartment());
        existingEmployee.setPhone(dto.getPhone());
        existingEmployee.setStatus(dto.getStatus());

        EmployeeEntity updatedEmployee = repository.save(existingEmployee);
        return convertToDTO(updatedEmployee);
    }

    private EmployeeDTO convertToDTO(EmployeeEntity employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDesignation(employee.getDesignation());
        dto.setSalary(employee.getSalary());
        dto.setDepartment(employee.getDepartment());
        dto.setPhone(employee.getPhone());
        dto.setStatus(employee.getStatus());
        return dto;
    }

    private EmployeeEntity convertToEntity(EmployeeDTO dto) {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(dto.getId());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDesignation(dto.getDesignation());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(dto.getDepartment());
        employee.setPhone(dto.getPhone());
        employee.setStatus(dto.getStatus());
        return employee;
    }

    public EmployeeDTO saveEmployee(EmployeeDTO dto) {
        EmployeeEntity employee = convertToEntity(dto);
        employee.setCreatedAt(LocalDateTime.now());
        employee.setUpdatedAt(LocalDateTime.now());
        if (employee.getStatus() == null || employee.getStatus().isBlank()) {
            employee.setStatus("ACTIVE");
        }
        EmployeeEntity savedEmployee = repository.save(employee);
        return convertToDTO(savedEmployee);
    }

    public EmployeeDTO getEmployeeById(Long id) {
        EmployeeEntity employee = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + id));
        return convertToDTO(employee);
    }

    public List<EmployeeDTO> getAllEmployees() {
        return repository.findAll().stream().map(this::convertToDTO).toList();
    }

    public Page<EmployeeDTO> getEmployees(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return repository.findAll(pageable).map(this::convertToDTO);
    }

    public List<EmployeeDTO> sortEmployees(String field) {
        return repository.findAll(Sort.by(field)).stream().map(this::convertToDTO).toList();
    }

    public List<EmployeeDTO> searchEmployees(String name) {
        return repository.findByFirstName(name).stream().map(this::convertToDTO).toList();
    }
}
//