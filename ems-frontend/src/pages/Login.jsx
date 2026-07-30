import "../styles/Login.css";
import { useNavigate } from "react-router-dom";
import { useState } from "react";
import { login } from "../services/AuthService";

function Login() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    const handleLogin = async () => {
        try {
            const response = await login({ username, password });
            localStorage.setItem("token", response.data.token);
            navigate("/dashboard");
        } catch (error) {
            alert("Invalid Username or Password");
        }
    };

    return (
        <div className="login-page">
            <div className="login-card">
                <h2 className="login-title">Enterprise HRMS</h2>
                <p className="text-muted mb-4">Secure access to employee, payroll, and people operations.</p>

                <div className="mb-3">
                    <label className="form-label">Username</label>
                    <input type="text" className="form-control" value={username} onChange={(e) => setUsername(e.target.value)} />
                </div>

                <div className="mb-3">
                    <label className="form-label">Password</label>
                    <input type="password" className="form-control" value={password} onChange={(e) => setPassword(e.target.value)} />
                </div>

                <button className="btn btn-primary btn-login" onClick={handleLogin}>Login</button>
            </div>
        </div>
    );
}

export default Login;