import api from "../api/api";

export const register = async (user) => {
  return await api.post("/api/auth/register", user);
};

export const login = async (email, password) => {

  const response = await api.post("/api/auth/login", {
    email,
    password,
  });

  localStorage.setItem("token", response.data.token);

  return response.data;
};

export const logout = () => {
  localStorage.removeItem("token");
};