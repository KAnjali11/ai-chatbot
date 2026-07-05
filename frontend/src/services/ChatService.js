import api from "../api/api";

export const sendMessage = async (message) => {
  const response = await api.post("/api/gemini", { message });
  return response.data;
};

export default {
  sendMessage,
};