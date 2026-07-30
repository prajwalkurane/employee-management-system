package com.ems.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.EmployeeDTO;

import com.ems.service.EmployeeService;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(
            @Valid @RequestBody EmployeeDTO dto) {

    	 EmployeeDTO savedEmployee = service.saveEmployee(dto);

    	    return ResponseEntity.status(201)
    	            .body(savedEmployee);
    }

//    @GetMapping
//    public List<EmployeeDTO> getAllEmployees() {
//        return service.getAllEmployees();
//    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
    	return ResponseEntity.ok(
                service.getEmployeeById(id));
    }

//    @PutMapping("/{id}")
//    public EmployeeDTO updateEmployee(
//            @PathVariable Long id,
//            @Valid @RequestBody EmployeeDTO dto) {
//
//        return service.updateEmployee(id, dto);
//    }
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO dto) {

        return ResponseEntity.ok(
                service.updateEmployee(id, dto));
    }
    
//    @DeleteMapping("/{id}")
//    public String deleteEmployee(@PathVariable Long id) {
//        service.deleteEmployee(id);
//        return "Employee Deleted Successfully";
//    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        service.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }
    
   
    //swagger documentation for get all employees :
    @Operation(summary = "Get all employees")
//    @GetMapping
//    public List<EmployeeDTO> getAllEmployees() {
//        return service.getAllEmployees();
//    }
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {

        return ResponseEntity.ok(
                service.getAllEmployees());
    }
    
    @GetMapping("/page")
    public Page<EmployeeDTO> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,@RequestParam(defaultValue="id")
            String sortBy) {
    	 
        return service.getEmployees(page, size, sortBy);
    }
    
    @GetMapping("/sort")
    public List<EmployeeDTO> sortEmployees(
            @RequestParam String field) {

        return service.sortEmployees(field);
    }
    
    @GetMapping("/search")
    public List<EmployeeDTO> searchEmployees(
            @RequestParam String name) {

        return service.searchEmployees(name);
    }
    
}


// old entity based mapping without DTO
//@RestController
//@RequestMapping("/api/employees")
//public class EmployeeController {
//	 private final EmployeeService service;
//
//	    public EmployeeController(EmployeeService service) {
//	        this.service = service;
//	    }
//
//	    @PostMapping
//	    public EmployeeEntity createEmployee(@Valid @RequestBody EmployeeEntity employee) {
//	        return service.saveEmployee(employee);
//	    } <old mapping without DTO>
//	    
//	    @PostMapping
//	    public EmployeeDTO createEmployee(
//	            @Valid @RequestBody EmployeeDTO dto) {
//
//	        return service.saveEmployee(dto);
//	    }
//	    
// 
//	    @GetMapping
//	    public List<EmployeeEntity> getAllEmployees() {
//	        return service.getAllEmployees();
//	    }
//	    
//	    @GetMapping("/{id}")
//	    public EmployeeEntity getEmployeeById(@PathVariable Long id) {
//	        return service.getEmployeeById(id);
//	    }
//
//	    @PutMapping("/{id}")
//	    public EmployeeEntity updateEmployee(@PathVariable Long id,
//	                                  @Valid @RequestBody EmployeeEntity employee) {
//	        return service.updateEmployee(id, employee);
//	    }
//
//	    @DeleteMapping("/{id}")
//	    public String deleteEmployee(@PathVariable Long id) {
//	        service.deleteEmployee(id);
//	        return "Employee Deleted Successfully";
//	    }   
//}
