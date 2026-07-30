import axios from "axios";

const BASE_URL =
    "http://localhost:8087/api/auth";

export const login = (loginData) => {
    return axios.post(
        `${BASE_URL}/login`,
        loginData
    );
};