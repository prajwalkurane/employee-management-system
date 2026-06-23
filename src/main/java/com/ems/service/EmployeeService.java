package com.ems.service;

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
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id : " + id));

        repository.delete(employee);
    }
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {

        EmployeeEntity existingEmployee = repository.findById(id).orElseThrow(() ->
            new ResourceNotFoundException( "Employee not found with id : " + id));

        existingEmployee.setFirstName(dto.getFirstName());
        existingEmployee.setLastName(dto.getLastName());
        existingEmployee.setEmail(dto.getEmail());
        existingEmployee.setDesignation(dto.getDesignation());
        existingEmployee.setSalary(dto.getSalary());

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

        return employee;
    }
    
    public EmployeeDTO saveEmployee(EmployeeDTO dto) {

        EmployeeEntity employee = convertToEntity(dto);

        EmployeeEntity savedEmployee = repository.save(employee);

        return convertToDTO(savedEmployee);
    }
    
    public EmployeeDTO getEmployeeById(Long id) {

        EmployeeEntity employee = repository.findById(id).orElseThrow(() ->
               new ResourceNotFoundException( "Employee not found with id : " + id));
        
        return convertToDTO(employee);
    }
    
    public List<EmployeeDTO> getAllEmployees() {

        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
    
    public Page<EmployeeDTO> getEmployees(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repository.findAll(pageable)
                .map(this::convertToDTO);
    }
    
    public List<EmployeeDTO> sortEmployees(String field) {

        return repository.findAll(Sort.by(field))
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
    public List<EmployeeDTO> searchEmployees(String name) {

        return repository.findByFirstName(name)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
    
}

     

//public List<EmployeeEntity> getAllEmployees() {
//return repository.findAll();
//}

//public void deleteEmployee(Long id) {
//repository.deleteById(id);
//}

//public EmployeeEntity saveEmployee(EmployeeEntity employee) {
//return repository.save(employee);
//}

//public EmployeeEntity saveEmployee(EmployeeEntity employee) {
//  return repository.save(employee);
//}

//public EmployeeEntity getEmployeeById(Long id) {
//return repository.findById(id)
//      .orElseThrow(() ->
//              new ResourceNotFoundException(
//                      "Employee not found with id : " + id));
//} //	: without DTO

//public EmployeeEntity updateEmployee(Long id, EmployeeEntity employee) {
//
//EmployeeEntity existingEmployee = repository.findById(id).orElseThrow(() ->
//				new ResourceNotFoundException(
//						"Employee not found with id : " + id));
//
//existingEmployee.setFirstName(employee.getFirstName());
//existingEmployee.setLastName(employee.getLastName());
//existingEmployee.setEmail(employee.getEmail());
//existingEmployee.setDesignation(employee.getDesignation());
//existingEmployee.setSalary(employee.getSalary());
//
//return repository.save(existingEmployee);
//}
//