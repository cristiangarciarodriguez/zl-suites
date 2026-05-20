import { crearBarraNavegacion } from "../components/navbar.js";
import { ApartamentoAPI } from "../api/apartamentoAPI.js";
import { crearTarjetaReserva } from "../components/reservaTarjeta.js";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const parametros = new URLSearchParams(window.location.search);
    const idApartamento = parametros.get("id")
    const root = document.getElementById("root");

    const apartamento = await ApartamentoAPI.obtenerPorId(idApartamento);
    const reservas = await ApartamentoAPI.obtenerReservas(idApartamento);

    document.title = `Apartamento ${apartamento.numero}`

    let htmlReservas = "";
    if (reservas.length == 0) {

        htmlReservas = `
        <p class="mensaje-vacio">Este apartamento no tiene reservas.
        </p>`
    } else {
        for (const reserva of reservas) {
            htmlReservas += crearTarjetaReserva(reserva);
        }
    }

    root.innerHTML = `
    <section class="formulario">
        <h2>Editar apartamento</h2>

        <form id="form-apartamento">
            <input type="number" id="numero" value="${apartamento.numero}">
            <input type="number" id="capacidad" value="${apartamento.capacidad}">
            <input type="number" id="precioNoche" value="${apartamento.precioNoche}">
            <button type="submit">Guardar cambios</button>
        </form>
    </section>

    <section class="hero">
        <h2>Reservas apartamento ${apartamento.numero}</h2>
    </section>

    <section class="contenedor-tarjetas">
        ${htmlReservas}
    </section>
`;

    const formulario = document.getElementById("form-apartamento");

    formulario.addEventListener("submit", async (event) => {
        event.preventDefault()

        const apartamento = {
            "numero": document.getElementById("numero").value,
            "capacidad": document.getElementById("capacidad").value,
            "precioNoche": document.getElementById("precioNoche").value
        }

        await ApartamentoAPI.actualizar(apartamento, idApartamento)
        window.location.href = "apartamentos.html";
    })
})