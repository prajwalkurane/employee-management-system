package com.ems.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ems.entity.EmployeeEntity;

public interface  EmployeeRepository extends JpaRepository<EmployeeEntity,Long>{
	 List<EmployeeEntity> findByFirstName(String firstName);
}
