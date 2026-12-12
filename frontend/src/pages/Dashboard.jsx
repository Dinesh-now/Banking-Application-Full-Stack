
import { useContext, useEffect, useState } from "react";
import { AuthContext } from "../context/AuthContext";
import api from "../services/api";
import { Link } from "react-router-dom";

function Dashboard() {
    const { logout } = useContext(AuthContext);
    const [accounts, setAccounts] = useState([]);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchAccounts = async () => {
            try {
                const response = await api.get("/accounts");
                setAccounts(response.data);
            } catch (error) {
                setError("Unable to load accounts");
            }
        };

        fetchAccounts();
    }, []);

    return (
        <div className="dashboard">
            <div className="dashboard-header">
                <div>
                    <h2>Banking Dashboard</h2>
                    <p>Welcome to Your Banking Application!</p>
                </div>

                <button className="logout-btn" onClick={logout}>
                    Logout
                </button>
            </div>

            <h3>My Bank Accounts</h3>

            {error && <p className="error">{error}</p>}

            <div className="account-container">
                {accounts.map((account) => (
                    <div className="account-card" key={account.id}>
                        <h3>Bank Account</h3>
                        <p>Account Number</p>
                        <h4>{account.accountNumber}</h4>
                        <p>Available Balance</p>
                        <h2>₹{account.balance}</h2>
                    </div>
                ))}
            </div>

            {accounts.length === 0 && !error && (
                <p>No bank accounts found.</p>
            )}

            <h3 className="operations-title">Banking Services</h3>

            <div className="operations">
                <Link to="/transaction">
                    <button>Deposit / Withdraw</button>
                </Link>

                <Link to="/transaction-history">
                    <button>Transaction History</button>
                </Link>

                <Link to="/transfer">
                    <button>Transfer Money</button>
                </Link>

                <Link to="/loan">
                    <button>Apply for Loan</button>
                </Link>

                <Link to="/loan-history">
                    <button>My Loan Applications</button>
                </Link>

                <Link to="/admin-loans">
                    <button>Admin Loan Management</button>
                </Link>
            </div>
        </div>
    );
}

export default Dashboard;
