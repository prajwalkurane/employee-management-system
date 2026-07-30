import { useEffect, useState } from "react";
import { getAllEmployees } from "../services/EmployeeService";
import StatCard from "../components/StatCard";
import "../styles/Dashboard.css";

function Dashboard() {
    const [employees, setEmployees] = useState([]);

    useEffect(() => {
        loadEmployees();
    }, []);

    const loadEmployees = async () => {
        const response = await getAllEmployees();
        setEmployees(response.data || []);
    };

    return (
        <div className="dashboard-shell">
            <h2 className="fw-bold mb-2">Enterprise HR Dashboard</h2>
            <p className="text-muted mb-4">Monitor workforce health, staffing, and people operations from one view.</p>

            <div className="dashboard-grid mb-4">
                <StatCard title="Employees" value={employees.length} icon="bi bi-people-fill" color="#2563eb" />
                <StatCard title="Departments" value="6" icon="bi bi-building" color="#16a34a" />
                <StatCard title="Payroll" value="₹8.7L" icon="bi bi-currency-rupee" color="#f59e0b" />
                <StatCard title="Active" value={employees.length} icon="bi bi-person-check-fill" color="#dc2626" />
            </div>

            <div className="dashboard-panel">
                <h4>What’s new in the HRMS</h4>
                <p>Employee CRUD, role-based access, audit tracking, departments, and a modern admin shell are now available in the workspace.</p>
            </div>
        </div>
    );
}

export default Dashboard;