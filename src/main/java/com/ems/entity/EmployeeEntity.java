package com.ems.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name="employees")
public class EmployeeEntity {

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

		@NotBlank(message = "First Name is required")
	    private String firstName;

		@NotBlank(message = "Last Name is required")
	    private String lastName;

		@Email(message = "Invalid Email Format")
	    private String email;

		 @NotBlank(message = "Designation is required")
	    private String designation;

		 @Positive(message = "Salary must be greater than zero")
	    private Double salary;

	    public EmployeeEntity() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getFirstName() {
	        return firstName;
	    }

	    public void setFirstName(String firstName) {
	        this.firstName = firstName;
	    }

	    public String getLastName() {
	        return lastName;
	    }

	    public void setLastName(String lastName) {
	        this.lastName = lastName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getDesignation() {
	        return designation;
	    }

	    public void setDesignation(String designation) {
	        this.designation = designation;
	    }

	    public Double getSalary() {
	        return salary;
	    }

	    public void setSalary(double i) {
	        this.salary = i;
	    }
	}
