import { useEffect, useState } from "react";
import { deleteEmployee, getAllEmployees } from "../services/EmployeeService";
import EmployeeForm from "../components/EmployeeForm";
import "../styles/Employees.css";

function Employees() {
    const [employees, setEmployees] = useState([]);
    const [showForm, setShowForm] = useState(false);

    useEffect(() => {
        loadEmployees();
    }, []);

    const loadEmployees = async () => {
        const response = await getAllEmployees();
        setEmployees(response.data || []);
    };

    const removeEmployee = async (id) => {
        if (!window.confirm("Delete this employee?")) return;
        await deleteEmployee(id);
        loadEmployees();
    };

    return (
        <div className="page-container">
            <div className="top-bar">
                <div>
                    <h2 className="page-title">Employee Management</h2>
                    <p className="text-muted mb-0">Maintain your workforce records and organizational structure.</p>
                </div>
                <button className="btn btn-primary" onClick={() => setShowForm(true)}>Add Employee</button>
            </div>

            <div className="table-card">
                {showForm && <EmployeeForm loadEmployees={loadEmployees} closeForm={() => setShowForm(false)} />}

                <table className="table table-hover table-bordered align-middle">
                    <thead className="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Designation</th>
                            <th>Department</th>
                            <th>Status</th>
                            <th>Salary</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {employees.map((employee) => (
                            <tr key={employee.id}>
                                <td>{employee.id}</td>
                                <td>{employee.firstName} {employee.lastName}</td>
                                <td>{employee.email}</td>
                                <td>{employee.designation}</td>
                                <td>{employee.department || "-"}</td>
                                <td>{employee.status || "ACTIVE"}</td>
                                <td>₹{employee.salary}</td>
                                <td>
                                    <button className="btn btn-danger btn-sm" onClick={() => removeEmployee(employee.id)}>Delete</button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
}

export default Employees;