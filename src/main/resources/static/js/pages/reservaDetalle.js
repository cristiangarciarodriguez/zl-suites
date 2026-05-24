import { crearBarraNavegacion } from "../components/navbar.js";
import { ReservaAPI } from "../api/reservaAPI.js";
import { ServicioExtraAPI } from "../api/servicioExtraAPI.js";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion()
    const parametros = new URLSearchParams(window.location.search);
    const idReserva = parametros.get("id")
    const root = document.getElementById("root");

    const reserva = await ReservaAPI.obtenerPorId(idReserva);
    const servicios = await ServicioExtraAPI.obtenerTodos()
    const serviciosReserva = reserva.servicios;

    //Creo los checkbox de los servicios extras
    let checkboxServicios = ""
    let servicioMarcado = false;
    let checked = "";
    for (const servicio of servicios) {
        servicioMarcado = false
        for (const servicioReserva of serviciosReserva) {
            if (servicio.id == servicioReserva.id) {
                servicioMarcado = true;
            }
        }
        if (servicioMarcado) {
            checked = "checked"
        }

        checkboxServicios += `
        <div class="checkbox-servicio">
            <input type="checkbox"
                class="checkbox-servicio-extra"
                value="${servicio.id}"
                ${checked}>
            <label>
                ${servicio.nombre}
                (${servicio.precio} €)
            </label>
        </div>
        `
    }

    root.innerHTML = `
    <section class="hero">
        <h2>Reserva ${reserva.id}</h2>
    </section>

    <section class="formulario">
        <h3>Datos de la reserva</h3>
        <p>Cliente:${reserva.cliente.nombre}</p>

        <p>Apartamento:${reserva.apartamento.numero}</p>

        <input type="date" id="fechaEntrada" value="${reserva.fechaEntrada}">
        <input type="date" id="fechaSalida" value="${reserva.fechaSalida}">
        <input type="number" id="numeroHuespedes" value="${reserva.numeroHuespedes}">

        <div class="contenedor-servicios">
            ${checkboxServicios}
        </div>

        <button id="boton-guardar">Guardar cambios</button>
        <button id="boton-eliminar">Eliminar reserva</button>
    </section>
`;

    //Actualizo reserva

    const botonGuardar = document.getElementById("boton-guardar")
})