
import { useEffect, useState } from "react";
import api from "../services/api";

function Transaction() {
    const [accounts, setAccounts] = useState([]);
    const [accountId, setAccountId] = useState("");
    const [amount, setAmount] = useState("");
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const fetchAccounts = async () => {
        try {
            const response = await api.get("/accounts");
            setAccounts(response.data);

            if (response.data.length > 0) {
                setAccountId(response.data[0].id);
            }
        } catch (error) {
            setError("Unable to load accounts");
        }
    };

    useEffect(() => {
        fetchAccounts();
    }, []);

    const handleTransaction = async (type) => {
        setMessage("");
        setError("");

        if (!accountId || Number(amount) <= 0) {
            setError("Please select an account and enter a valid amount");
            return;
        }

        try {
            const endpoint = type === "DEPOSIT"
                ? `/accounts/${accountId}/deposit`
                : `/accounts/${accountId}/withdraw`;

            await api.post(endpoint, null, {
                params: { amount }
            });

            setMessage(`${type} successful!`);
            setAmount("");
            fetchAccounts();

        } catch (error) {
            setError(
                error.response?.data?.message ||
                `${type} failed. Please try again.`
            );
        }
    };

    return (
        <div className="transaction-page">
            <div className="transaction-card">

                <h2>Deposit / Withdraw</h2>

                <p className="auth-subtitle">
                    Manage Your Bank Transactions
                </p>

                <label>Select Bank Account</label>

                <select
                    value={accountId}
                    onChange={(e) => setAccountId(e.target.value)}
                >
                    {accounts.map((account) => (
                        <option key={account.id} value={account.id}>
                            {account.accountNumber}
                        </option>
                    ))}
                </select>

                <label>Transaction Amount (₹)</label>

                <input
                    type="number"
                    placeholder="Enter amount"
                    value={amount}
                    onChange={(e) => setAmount(e.target.value)}
                />

                <div className="transaction-buttons">
                    <button onClick={() => handleTransaction("DEPOSIT")}>
                        Deposit
                    </button>

                    <button
                        className="withdraw-btn"
                        onClick={() => handleTransaction("WITHDRAW")}
                    >
                        Withdraw
                    </button>
                </div>

                {message && <p className="success">{message}</p>}
                {error && <p className="error">{error}</p>}

            </div>
        </div>
    );
}

export default Transaction;
