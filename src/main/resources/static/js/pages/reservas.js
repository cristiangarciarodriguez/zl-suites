import { crearBarraNavegacion } from "../components/navbar.js";
import { ReservaAPI } from "../api/reservaAPI.js";
import { crearTarjetaReserva } from "../components/reservaTarjeta.js";
import { ClienteAPI } from "../api/clienteAPI.js";
import { ApartamentoAPI } from "../api/apartamentoAPI.js";
import { ServicioExtraAPI } from "../api/servicioExtraAPI.js";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const root = document.getElementById("root")

    const reservas = await ReservaAPI.obtenerTodas();
    const clientes = await ClienteAPI.obtenerTodos();
    const apartamentos = await ApartamentoAPI.obtenerTodos();
    const servicios = await ServicioExtraAPI.obtenerTodos();

    let opcionesClientes = ""
    let opcionesApartamentos = ""
    let listaReservas = ""
    let checkboxServicios = ""

    // Construyo las opciones del select de clientes
    for (const cliente of clientes) {
        opcionesClientes += `
        <option value="${cliente.id}">${cliente.nombre}</option>
        `
    }
    // Construyo las opciones del select de apartamentos
    for (const apartamento of apartamentos) {
        opcionesApartamentos += `
        <option value="${apartamento.id}">Apartamento ${apartamento.numero}</option>
        `
    }

    //Creo los checkbox de los servicios extras
    for (const servicio of servicios) {
        checkboxServicios += `
        <div class="checkbox-servicio">
            <input type="checkbox" class="checkbox-servicio-extra" value="${servicio.id}">
            <label>
                ${servicio.nombre}
                (${servicio.precio} €)
            </label>
        </div>
    `;
    }

    // Creo la lista de reservas
    for (const reserva of reservas) {
        listaReservas += crearTarjetaReserva(reserva)
    }

    root.innerHTML = `
    <section class="hero">
        <h2>Reservas</h2>

        <p>Gestiona las reservas registradas en ZL Suites.</p>
    </section>

    <section class="formulario">
        <h3>Nueva reserva</h3>
        <form id="form-reserva">

            <select id="cliente">
                <option value="">Selecciona un cliente</option>
                ${opcionesClientes}
            </select>

            <select id="apartamento">
                <option value="">Selecciona un apartamento</option>
                ${opcionesApartamentos}
            </select>

            <input type="date" id="fechaEntrada">
            <input type="date" id="fechaSalida">
            <input type="number" id="numeroHuespedes" placeholder="Número de huéspedes">

            <div class="contenedor-servicios">
                <h4>Servicios extra</h4>
                ${checkboxServicios}
            </div>

            <button type="submit">Guardar reserva</button>

        </form>
    </section>

    <section class="hero">
        <h3>Lista de reservas</h3>
        <input type="text" id="buscador-reservas" placeholder="Filtrar por cliente">
    </section>

    <section id="contenedor-reservas" class="contenedor-tarjetas">
        ${listaReservas}
    </section>
`;

    //Crear nueva reserva desde formulario
    const formulario = document.getElementById("form-reserva")
    formulario.addEventListener("submit", async (event) => {
        event.preventDefault()

        const checkboxes = document.querySelectorAll(".checkbox-servicio-extra")
        let serviciosContratados = []

        for (const checkbox of checkboxes) {
            if (checkbox.checked) {
                serviciosContratados.push({
                    "id": checkbox.value
                })
            }
        }

        const reserva = {
            "fechaEntrada": document.getElementById("fechaEntrada").value,
            "fechaSalida": document.getElementById("fechaSalida").value,
            "numeroHuespedes": document.getElementById("numeroHuespedes").value,
            "cliente": {
                "id": document.getElementById("cliente").value
            },
            "apartamento": {
                "id": document.getElementById("apartamento").value
            },
            "servicios": serviciosContratados
        }
        await ReservaAPI.crear(reserva)
        location.reload()
    })
})