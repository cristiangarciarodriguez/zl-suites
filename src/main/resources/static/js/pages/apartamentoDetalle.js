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
    <section class="panel-apartamento">

        <div class="apartamento-header">
            <div class="icono-apartamento">🏢</div>

            <div class="apartamento-info">
                <h2>Apartamento ${apartamento.numero}</h2>

                <div class="resumen-apartamento">
                    <div class="resumen-card">
                        <span>Capacidad</span>
                        <strong>${apartamento.capacidad} huéspedes</strong>
                    </div>

                    <div class="resumen-card">
                        <span>Precio por noche</span>
                        <strong>${apartamento.precioNoche} €</strong>
                    </div>

                    <div class="resumen-card">
                        <span>Estado</span>
                        <strong class="estado-disponible">Disponible</strong>
                    </div>
                </div>
            </div>
        </div>
    <div class="separador"></div>
        <h3>Editar datos del apartamento</h3>

        <form id="form-apartamento" class="form-apartamento-detalle">
            <div class="campo-formulario">
                <label for="numero">Número de apartamento</label>
                <input type="number" id="numero" value="${apartamento.numero}">
            </div>

            <div class="campo-formulario">
                <label for="capacidad">Capacidad</label>
                <input type="number" id="capacidad" value="${apartamento.capacidad}">
            </div>

            <div class="campo-formulario">
                <label for="precioNoche">Precio por noche (€)</label>
                <input type="number" id="precioNoche" value="${apartamento.precioNoche}">
            </div>

            <button type="submit">Guardar cambios</button>
        </form>

    </section>

    <section class="cabecera-reservas-apartamento">
        <h2>Reservas de este apartamento</h2>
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