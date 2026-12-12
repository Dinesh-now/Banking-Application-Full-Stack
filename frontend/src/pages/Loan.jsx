
import { useState } from "react";
import api from "../services/api";

function Loan() {
    const [amount, setAmount] = useState("");
    const [interestRate, setInterestRate] = useState("");
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const handleApplyLoan = async (e) => {
        e.preventDefault();

        setMessage("");
        setError("");

        if (Number(amount) <= 0 || Number(interestRate) <= 0) {
            setError("Please enter valid loan details");
            return;
        }

        try {
            await api.post("/loans", {
                amount: Number(amount),
                interestRate: Number(interestRate)
            });

            setMessage("Loan application submitted successfully!");
            setAmount("");
            setInterestRate("");

        } catch (error) {
            setError(
                error.response?.data?.message ||
                "Loan application failed. Please try again."
            );
        }
    };

    return (
        <div className="loan-page">
            <div className="loan-card">

                <h2>Apply for a Loan</h2>

                <p className="auth-subtitle">
                    Apply for Your Banking Loan
                </p>

                <form onSubmit={handleApplyLoan}>

                    <label>Loan Amount (₹)</label>
                    <input
                        type="number"
                        placeholder="Enter loan amount"
                        value={amount}
                        onChange={(e) => setAmount(e.target.value)}
                        required
                    />

                    <label>Interest Rate (%)</label>
                    <input
                        type="number"
                        step="0.01"
                        placeholder="Enter interest rate"
                        value={interestRate}
                        onChange={(e) => setInterestRate(e.target.value)}
                        required
                    />

                    <button type="submit" className="loan-button">
                        Apply Loan
                    </button>

                    {message && <p className="success">{message}</p>}
                    {error && <p className="error">{error}</p>}

                </form>

            </div>
        </div>
    );
}

export default Loan;