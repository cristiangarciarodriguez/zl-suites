import { fetchApi } from "../utils/apiUtils.js";

export const ReservaAPI = {
    obtenerTodas: () => fetchApi("GET", "/reservas"),

    obtenerPorId: (id) => fetchApi("GET", `/reservas/${id}`),

    obtenerPorIdCliente: (idCliente) => fetchApi("GET", `/reservas/cliente/${idCliente}`),

    obtenerPorApartamento: (numApartamento) => fetchApi("GET", `/reservas/apartamento/${numApartamento}`),

    crear: (reserva) => fetchApi("POST", "/reservas", reserva),

    actualizar: (reserva, id) => fetchApi("PUT", `/reservas/${id}`, reserva),

    eliminar: (id) => fetchApi("DELETE", `/reservas/${id}`)
}