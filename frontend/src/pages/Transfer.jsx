
import { useEffect, useState } from "react";
import api from "../services/api";

function Transfer() {
    const [accounts, setAccounts] = useState([]);
    const [fromAccountId, setFromAccountId] = useState("");
    const [toAccountId, setToAccountId] = useState("");
    const [amount, setAmount] = useState("");
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchAccounts = async () => {
            try {
                const response = await api.get("/accounts");
                setAccounts(response.data);

                if (response.data.length > 0) {
                    setFromAccountId(response.data[0].id);
                }
            } catch (error) {
                setError("Unable to load accounts");
            }
        };

        fetchAccounts();
    }, []);

    const handleTransfer = async () => {
        setMessage("");
        setError("");

        if (!fromAccountId || !toAccountId || Number(amount) <= 0) {
            setError("Please enter valid transfer details");
            return;
        }

        if (Number(fromAccountId) === Number(toAccountId)) {
            setError("Source and receiver accounts cannot be the same");
            return;
        }

        try {
            const response = await api.post("/accounts/transfer", null, {
                params: { fromAccountId, toAccountId, amount }
            });

            setMessage(
                typeof response.data === "string"
                    ? response.data
                    : "Transfer successful!"
            );

            setToAccountId("");
            setAmount("");

        } catch (error) {
            setError(
                error.response?.data?.message ||
                "Transfer failed. Please try again."
            );
        }
    };

    return (
        <div className="transfer-page">
            <div className="transfer-card">

                <h2>Transfer Money</h2>

                <p className="auth-subtitle">
                    Transfer Money Securely
                </p>

                <label>Source Account</label>

                <select
                    value={fromAccountId}
                    onChange={(e) => setFromAccountId(e.target.value)}
                >
                    {accounts.map((account) => (
                        <option key={account.id} value={account.id}>
                            {account.accountNumber}
                        </option>
                    ))}
                </select>

                <label>Receiver Account ID</label>

                <input
                    type="number"
                    placeholder="Enter receiver account ID"
                    value={toAccountId}
                    onChange={(e) => setToAccountId(e.target.value)}
                />

                <label>Transfer Amount (₹)</label>

                <input
                    type="number"
                    placeholder="Enter amount"
                    value={amount}
                    onChange={(e) => setAmount(e.target.value)}
                />

                <button
                    className="transfer-button"
                    onClick={handleTransfer}
                >
                    Transfer Money
                </button>

                {message && <p className="success">{message}</p>}
                {error && <p className="error">{error}</p>}

            </div>
        </div>
    );
}

export default Transfer;