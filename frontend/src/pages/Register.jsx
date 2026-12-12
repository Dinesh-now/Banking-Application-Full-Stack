
import { useState } from "react";
import api from "../services/api";

function Register() {
    const [name, setName] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const handleRegister = async (e) => {
        e.preventDefault();

        setMessage("");
        setError("");

        try {
            await api.post("/users", {
                name,
                email,
                password
            });

            setMessage("Registration successful! Please login.");

            setName("");
            setEmail("");
            setPassword("");

        } catch (error) {
            setError(
                error.response?.data?.message ||
                "Registration failed. Please try again."
            );
        }
    };

    return (
        <div className="auth-page">
            <div className="auth-card">

                <h2>Create Account</h2>

                <p className="auth-subtitle">
                    Register for Your Banking Account
                </p>

                <form onSubmit={handleRegister}>

                    <label>Full Name</label>
                    <input
                        type="text"
                        placeholder="Enter your name"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                        required
                    />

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
                        Register
                    </button>

                    {message && (
                        <p className="success">{message}</p>
                    )}

                    {error && (
                        <p className="error">{error}</p>
                    )}

                </form>

            </div>
        </div>
    );
}

export default Register;
