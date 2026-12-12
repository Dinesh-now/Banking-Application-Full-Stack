
import { BrowserRouter, Routes, Route, Link, Navigate } from "react-router-dom";
import { useContext } from "react";
import { AuthContext } from "./context/AuthContext";

import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import Transaction from "./pages/Transaction";
import TransactionHistory from "./pages/TransactionHistory";
import Transfer from "./pages/Transfer";
import Loan from "./pages/Loan";
import LoanHistory from "./pages/LoanHistory";
import AdminLoans from "./pages/AdminLoans";

import "./App.css";

function ProtectedRoute({ children }) {
    const { isAuthenticated } = useContext(AuthContext);

    return isAuthenticated ? children : <Navigate to="/login" />;
}

function App() {
    const { isAuthenticated } = useContext(AuthContext);

    return (
        <BrowserRouter>
            <div>
                <nav>
                    {isAuthenticated ? (
                        <Link to="/dashboard">Dashboard</Link>
                    ) : (
                        <>
                            <Link to="/login">Login</Link>
                            {" | "}
                            <Link to="/register">Register</Link>
                        </>
                    )}
                </nav>

                <Routes>
                    <Route path="/" element={<Login />} />
                    <Route path="/login" element={<Login />} />
                    <Route path="/register" element={<Register />} />

                    <Route path="/dashboard" element={
                        <ProtectedRoute>
                            <Dashboard />
                        </ProtectedRoute>
                    } />

                    <Route path="/transaction" element={
                        <ProtectedRoute>
                            <Transaction />
                        </ProtectedRoute>
                    } />

                    <Route path="/transaction-history" element={
                        <ProtectedRoute>
                            <TransactionHistory />
                        </ProtectedRoute>
                    } />

                    <Route path="/transfer" element={
                        <ProtectedRoute>
                            <Transfer />
                        </ProtectedRoute>
                    } />

                    <Route path="/loan" element={
                        <ProtectedRoute>
                            <Loan />
                        </ProtectedRoute>
                    } />

                    <Route path="/loan-history" element={
                        <ProtectedRoute>
                            <LoanHistory />
                        </ProtectedRoute>
                    } />

                    <Route path="/admin-loans" element={
                        <ProtectedRoute>
                            <AdminLoans />
                        </ProtectedRoute>
                    } />
                </Routes>
            </div>
        </BrowserRouter>
    );
}

export default App;