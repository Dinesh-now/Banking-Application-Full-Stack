import { useEffect, useState } from "react";
import api from "../services/api";

function AdminLoans() {
    const [loans, setLoans] = useState([]);
    const [error, setError] = useState("");
    const [message, setMessage] = useState("");

    const fetchLoans = async () => {
        try {
            const response = await api.get("/admin/loans");
            setLoans(response.data);
            setError("");
        } catch (error) {
            setError("Unable to load loan applications");
        }
    };

    useEffect(() => {
        fetchLoans();
    }, []);

    const updateStatus = async (id, status) => {
        setError("");
        setMessage("");

        try {
            await api.put(`/admin/loans/${id}/status`, { status });

            setMessage(`Loan ${id} updated to ${status}`);
            fetchLoans();
        } catch (error) {
            setError(
                error.response?.data?.message ||
                "Unable to update loan status"
            );
        }
    };

    return (
        <div className="admin-loans-page">
            <div className="admin-loans-card">
                <h2>Admin - Loan Management</h2>

                {message && <p className="success">{message}</p>}
                {error && <p className="error">{error}</p>}

                {loans.length === 0 && !error && (
                    <p className="empty-message">
                        No loan applications found.
                    </p>
                )}

                {loans.length > 0 && (
                    <div className="admin-table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>Loan ID</th>
                                    <th>Applicant</th>
                                    <th>Email</th>
                                    <th>Amount</th>
                                    <th>Interest</th>
                                    <th>Status</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>

                            <tbody>
                                {loans.map((loan) => (
                                    <tr key={loan.id}>
                                        <td>{loan.id}</td>
                                        <td>{loan.userName}</td>
                                        <td>{loan.userEmail}</td>
                                        <td>₹{loan.amount}</td>
                                        <td>{loan.interestRate}%</td>
                                        <td>
                                            <span className={`loan-status ${loan.status?.toLowerCase()}`}>
                                                {loan.status}
                                            </span>
                                        </td>
                                        <td>
                                            <div className="admin-actions">
                                                {loan.status === "APPLIED" && (
                                                    <>
                                                        <button
                                                            onClick={() => updateStatus(loan.id, "APPROVED")}
                                                        >
                                                            Approve
                                                        </button>

                                                        <button
                                                            className="reject-btn"
                                                            onClick={() => updateStatus(loan.id, "REJECTED")}
                                                        >
                                                            Reject
                                                        </button>
                                                    </>
                                                )}

                                                {loan.status === "APPROVED" && (
                                                    <button
                                                        onClick={() => updateStatus(loan.id, "DISBURSED")}
                                                    >
                                                        Disburse
                                                    </button>
                                                )}

                                                {loan.status === "DISBURSED" && (
                                                    <button
                                                        onClick={() => updateStatus(loan.id, "REPAID")}
                                                    >
                                                        Mark as Repaid
                                                    </button>
                                                )}

                                                {["REJECTED", "REPAID"].includes(loan.status) && (
                                                    <span>-</span>
                                                )}
                                            </div>
                                        </td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                )}
            </div>
        </div>
    );
}

export default AdminLoans;