import { useEffect, useState } from "react";
import { fetchPayments, refund } from "../services/paymentService";
import PaymentTable from "../components/PaymentsTable";
import "../styles/dashboard.css";

const Dashboard = () => {
  const [payments, setPayments] = useState([]);

  const loadPayments = async () => {
    const data = await fetchPayments();
    setPayments(data);
  };

  useEffect(() => {
    loadPayments();
  }, []);

  const handleRefund = async (id) => {
    await refund(id);
    loadPayments();
  };

  return (
    <div className="dashboard">
      <div className="dashboard-card">
        <h2>Payment Management Dashboard</h2>
        <PaymentTable payments={payments} onRefund={handleRefund} />
      </div>
    </div>
  );
};

export default Dashboard;
