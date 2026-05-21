import { fetchApi } from "../utils/apiUtils.js";

export const ClienteAPI = {
    obtenerTodos: () => fetchApi("GET", "/clientes"),

    obtenerPorId: (id) => fetchApi("GET", `/clientes/${id}`),

    obtenerReservas: (id) => fetchApi("GET", `/clientes/${id}/reservas`),

    crear: (cliente) => fetchApi("POST", "/clientes", cliente),

    actualizar: (cliente, id) => fetchApi("PUT", `/clientes/${id}`, cliente),

    eliminar: (id) => fetchApi("DELETE", `/clientes/${id}`)

}