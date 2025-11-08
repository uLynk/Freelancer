import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8082", // backend Spring Boot
});

export const getFreelancers = async () => {
  const { data } = await api.get("/freelancers");
  return data;
};

export const getFreelancerById = async (id: string) => {
  const { data } = await api.get(`/freelancers/${id}`);
  return data;
};
