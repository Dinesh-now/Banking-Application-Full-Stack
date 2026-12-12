import { useEffect, useState } from "react";
import api from "../services/api";

function LoanHistory() {
    const [loans, setLoans] = useState([]);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchLoans = async () => {
            try {
                const response = await api.get("/loans");
                setLoans(response.data);
            } catch (error) {
                setError("Unable to load loan applications");
            }
        };

        fetchLoans();
    }, []);

    return (
        <div className="loan-history-page">
            <div className="loan-history-card">
                <h2>My Loan Applications</h2>

                {error && <p className="error">{error}</p>}

                {!error && loans.length === 0 && (
                    <p className="empty-message">
                        No loan applications found.
                    </p>
                )}

                {loans.length > 0 && (
                    <div className="loan-table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>Loan ID</th>
                                    <th>Amount</th>
                                    <th>Interest Rate</th>
                                    <th>Status</th>
                                </tr>
                            </thead>

                            <tbody>
                                {loans.map((loan) => (
                                    <tr key={loan.id}>
                                        <td>{loan.id}</td>
                                        <td>₹{loan.amount}</td>
                                        <td>{loan.interestRate}%</td>
                                        <td>
                                            <span className={`loan-status ${loan.status?.toLowerCase()}`}>
                                                {loan.status}
                                            </span>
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

export default LoanHistory;