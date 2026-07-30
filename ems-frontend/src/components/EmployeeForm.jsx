import { useState } from "react";
import { createEmployee } from "../services/EmployeeService";

function EmployeeForm({ loadEmployees, closeForm }) {
    const [employee, setEmployee] = useState({
        firstName: "",
        lastName: "",
        email: "",
        designation: "",
        department: "",
        phone: "",
        status: "ACTIVE",
        salary: ""
    });

    const handleChange = (e) => {
        setEmployee({ ...employee, [e.target.name]: e.target.value });
    };

    const saveEmployee = async () => {
        try {
            await createEmployee({ ...employee, salary: Number(employee.salary) });
            alert("Employee added successfully");
            loadEmployees();
            closeForm();
        } catch (error) {
            console.log(error);
            alert("Unable to save employee");
        }
    };

    return (
        <div className="card shadow p-4 mb-4">
            <h3 className="mb-4">Add Employee</h3>
            <div className="row g-3">
                <div className="col-md-6"><input className="form-control" placeholder="First Name" name="firstName" value={employee.firstName} onChange={handleChange} /></div>
                <div className="col-md-6"><input className="form-control" placeholder="Last Name" name="lastName" value={employee.lastName} onChange={handleChange} /></div>
                <div className="col-md-6"><input className="form-control" placeholder="Email" name="email" value={employee.email} onChange={handleChange} /></div>
                <div className="col-md-6"><input className="form-control" placeholder="Phone" name="phone" value={employee.phone} onChange={handleChange} /></div>
                <div className="col-md-6"><input className="form-control" placeholder="Designation" name="designation" value={employee.designation} onChange={handleChange} /></div>
                <div className="col-md-6"><input className="form-control" placeholder="Department" name="department" value={employee.department} onChange={handleChange} /></div>
                <div className="col-md-6"><input className="form-control" placeholder="Salary" name="salary" value={employee.salary} onChange={handleChange} /></div>
                <div className="col-md-6">
                    <select className="form-select" name="status" value={employee.status} onChange={handleChange}>
                        <option value="ACTIVE">Active</option>
                        <option value="PROBATION">Probation</option>
                        <option value="INACTIVE">Inactive</option>
                    </select>
                </div>
            </div>
            <div className="d-flex gap-2 mt-4">
                <button className="btn btn-success" onClick={saveEmployee}>Save</button>
                <button className="btn btn-secondary" onClick={closeForm}>Cancel</button>
            </div>
        </div>
    );
}

export default EmployeeForm;