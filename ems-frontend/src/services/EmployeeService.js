import axios from "axios";

const BASE_URL = "http://localhost:8087/api/employees";

function getToken() {
    return localStorage.getItem("token");
}

const config = () => ({
    headers: {
        Authorization: `Bearer ${getToken()}`
    }
});

export const getAllEmployees = () =>
    axios.get(BASE_URL, config());

export const getEmployeeById = (id) =>
    axios.get(`${BASE_URL}/${id}`, config());

export const createEmployee = (employee) =>
    axios.post(BASE_URL, employee, config());

export const updateEmployee = (id, employee) =>
    axios.put(`${BASE_URL}/${id}`, employee, config());

export const deleteEmployee = (id) =>
    axios.delete(`${BASE_URL}/${id}`, config());