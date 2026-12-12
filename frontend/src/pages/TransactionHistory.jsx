
import { useEffect, useState } from "react";
import api from "../services/api";

function TransactionHistory() {
    const [transactions, setTransactions] = useState([]);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchTransactions = async () => {
            try {
                const response = await api.get("/transactions");
                setTransactions(response.data);
            } catch (error) {
                setError("Unable to load transaction history");
            }
        };

        fetchTransactions();
    }, []);

    return (
        <div className="history-page">
            <div className="history-card">

                <h2>Transaction History</h2>

                <p className="auth-subtitle">
                    View Your Recent Banking Transactions
                </p>

                {error && <p className="error">{error}</p>}

                {transactions.length > 0 && (
                    <div className="table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>Transaction ID</th>
                                    <th>Type</th>
                                    <th>Amount</th>
                                    <th>Date</th>
                                </tr>
                            </thead>

                            <tbody>
                                {transactions.map((transaction) => (
                                    <tr key={transaction.id}>
                                        <td>{transaction.id}</td>
                                        <td>{transaction.type}</td>
                                        <td>₹{transaction.amount}</td>
                                        <td>{transaction.date}</td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                )}

                {transactions.length === 0 && !error && (
                    <p className="empty-message">
                        No transactions found.
                    </p>
                )}

            </div>
        </div>
    );
}

export default TransactionHistory;
