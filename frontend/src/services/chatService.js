import API from "../api/axios";

export const askQuestion = async (data) => {

  const response = await API.post(
    "/chat",
    data
  );

  return response.data;
};

export const generateSummary = async (fileId) => {

  const response = await API.post(
    "/summary",
    { fileId }
  );

  return response.data;
};