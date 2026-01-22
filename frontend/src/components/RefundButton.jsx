const RefundButton = ({ id, onRefund }) => {
  return (
    <button className="refund-btn" onClick={() => onRefund(id)}>
      Refund
    </button>
  );
};

export default RefundButton;
