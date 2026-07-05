import axios from "axios";

const API_URL = "http://localhost:8081/api/chat";

export const sendMessage = async (message) => {
  const token = localStorage.getItem("token");

  console.log("Token:", token);

  const response = await axios.post(
    API_URL,
    { message },
    {
      headers: {
        Authorization: `Bearer ${token}`,
        "Content-Type": "application/json",
      },
    }
  );

  return response.data;
};