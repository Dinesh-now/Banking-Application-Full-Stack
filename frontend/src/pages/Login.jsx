
import { useState, useContext } from "react";
import { AuthContext } from "../context/AuthContext";
import api from "../services/api";
import { useNavigate } from "react-router-dom";

function Login() {
    const { login } = useContext(AuthContext);

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();
        setError("");

        try {
            const response = await api.post("/auth/login", {
                email,
                password
            });

            login(response.data);
            navigate("/dashboard");

        } catch (error) {
            setError("Invalid email or password");
        }
    };

    return (
        <div className="auth-page">
            <div className="auth-card">

                <h2>Welcome Back!</h2>
                <p className="auth-subtitle">
                    Login to your Banking Account
                </p>

                <form onSubmit={handleLogin}>

                    <label>Email Address</label>
                    <input
                        type="email"
                        placeholder="Enter your email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        required
                    />

                    <label>Password</label>
                    <input
                        type="password"
                        placeholder="Enter your password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />

                    <button type="submit" className="auth-button">
                        Login
                    </button>

                    {error && <p className="error">{error}</p>}

                </form>

            </div>
        </div>
    );
}

export default Login;
