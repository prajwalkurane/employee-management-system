import { useNavigate } from "react-router-dom";
import "../styles/Navbar.css";

function Navbar() {
    const navigate = useNavigate();

    const logout = () => {
        localStorage.removeItem("token");
        navigate("/");
    };

    return (
        <nav className="navbar-custom">
            <h4>Welcome Admin</h4>
            <button className="btn btn-danger" onClick={logout}>Logout</button>
        </nav>
    );
}

export default Navbar;
