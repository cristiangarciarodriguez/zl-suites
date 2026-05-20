import { fetchApi } from "../utils/apiUtils.js";

export const ApartamentoAPI = {
    obtenerTodos: () => fetchApi("GET", "/apartamentos"),

    obtenerPorId: (id) => fetchApi("GET", `/apartamentos/${id}`),

    obtenerPorNumero: (numero) => fetchApi("GET", `/apartamentos/numero/${numero}`),

    crear: (apartamento) => fetchApi("POST", "/apartamentos", apartamento),

    actualizar: (apartamento, id) => fetchApi("PUT", `/apartamentos/${id}`, apartamento),

    obtenerReservas: (id) => fetchApi("GET", `/apartamentos/${id}/reservas`),

    eliminar: (id) => fetchApi("DELETE", `/apartamentos/${id}`)

}