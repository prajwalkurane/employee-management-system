package com.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.dto.ApiResponse;
import com.ems.entity.DepartmentEntity;
import com.ems.exception.ResourceNotFoundException;
import com.ems.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<DepartmentEntity> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public DepartmentEntity saveDepartment(DepartmentEntity department) {
        return departmentRepository.save(department);
    }

    public ApiResponse deleteDepartment(Long id) {
        DepartmentEntity department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        departmentRepository.delete(department);
        return new ApiResponse(true, "Department deleted successfully");
    }
}
