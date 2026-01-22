import { getPayments, refundPayment } from "../api/PaymentsApi";

export const fetchPayments = async () => {
  return await getPayments(); // already returns data
};

export const refund = async (id) => {
  await refundPayment(id);
};
