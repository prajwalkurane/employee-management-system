import { Link, useLocation } from "react-router-dom";
import "../styles/Sidebar.css";

function Sidebar() {
    const location = useLocation();
    const links = [
        { to: "/dashboard", label: "Dashboard", icon: "bi bi-speedometer2" },
        { to: "/employees", label: "Employees", icon: "bi bi-people-fill" },
        { to: "/reports", label: "Reports", icon: "bi bi-file-earmark-bar-graph" },
        { to: "/settings", label: "Settings", icon: "bi bi-gear-fill" }
    ];

    return (
        <div className="sidebar">
            <h3 className="logo">HRMS</h3>
            <ul>
                {links.map((link) => (
                    <li key={link.to}>
                        <Link to={link.to} className={location.pathname === link.to ? "active" : ""}>
                            <i className={link.icon}></i>
                            {link.label}
                        </Link>
                    </li>
                ))}
            </ul>
        </div>
    );
}

export default Sidebar;