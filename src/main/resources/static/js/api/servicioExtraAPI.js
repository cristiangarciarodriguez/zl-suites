import { fetchApi } from "../utils/apiUtils.js";

export const ServicioExtraAPI = {
    obtenerTodos: () => fetchApi("GET", "/servicios"),

    obtenerPorId: (id) => fetchApi("GET", `/servicios/${id}`),

    crear: (servicio) => fetchApi("POST", "/servicios", servicio),

    actualizar: (servicio, id) => fetchApi("PUT", `/servicios/${id}`, servicio),

    eliminar: (id) => fetchApi("DELETE", `/servicios/${id}`)
}