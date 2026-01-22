import RefundButton from "./RefundButton";

const PaymentTable = ({ payments }) => {
  return (
    <table className="payment-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Order ID</th>
          <th>Amount (₹)</th>
          <th>Method</th>
          <th>Status</th>
          <th>Action</th>
        </tr>
      </thead>

      <tbody>
        {payments.map((p) => (
          <tr key={p.paymentId}>
            <td>{p.paymentId}</td>
            <td>{p.orderId}</td>
            <td>{p.amount}</td>
            <td>{p.paymentMethod}</td>
            <td>
              <span className={`status ${p.paymentStatus.toLowerCase()}`}>
                {p.paymentStatus}
              </span>
            </td>
            <td>
              {p.paymentStatus === "PAID" ? (
                <RefundButton id={p.paymentId} />
              ) : (
                <span className="disabled">—</span>
              )}
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
};

export default PaymentTable;
