import axios from "axios";

export const getPayments = async () => {
  const response = await axios.get(
    "http://localhost:8080/api/payments"
  );
  return response.data;
};

export const refundPayment = async (id) => {
  return axios.put(
    `http://localhost:8080/api/payments/refund/${id}`
  );
};
