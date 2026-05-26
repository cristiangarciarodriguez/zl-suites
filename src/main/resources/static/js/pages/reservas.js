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

    root.innerHTML = `
    <section class="hero">
        <h2>Reservas</h2>

        <p>Gestiona las reservas registradas en ZL Suites.</p>
    </section>

    <section class="formulario">
        <h3>Nueva reserva</h3>
        <form id="form-reserva">

        <div class="campo-formulario">
            <label for="cliente">Cliente</label>

            <select id="cliente">
                <option value="">Selecciona un cliente</option>
                ${opcionesClientes}
            </select>
        </div>

        <div class="campo-formulario">
            <label for="apartamento">Apartamento</label>

            <select id="apartamento">
                <option value="">Selecciona un apartamento</option>
                ${opcionesApartamentos}
            </select>
        </div>

        <div class="campo-formulario">
            <label for="fechaEntrada">Fecha de entrada</label>
            <input type="date" id="fechaEntrada">
        </div>

        <div class="campo-formulario">
            <label for="fechaSalida">Fecha de salida</label>
            <input type="date" id="fechaSalida">
        </div>

        <div class="campo-formulario">
            <label for="numeroHuespedes">Número de huéspedes</label>
            <input type="number" id="numeroHuespedes" min="1" placeholder="Número de huéspedes">
        </div>
            
        <div class="contenedor-servicios">
            <h4>Servicios extra</h4>
            ${checkboxServicios}
        </div>

        <button type="submit">Guardar reserva</button>

        </form>
    </section>

    <section class="hero">

        <h3>Lista de reservas</h3>

        <div class="filtros-reservas">
            <input type="text" id="filtro-cliente" placeholder="Buscar cliente">

            <select id="filtro-apartamento">
                <option value="">Todos los apartamentos</option>
                ${opcionesApartamentos}
            </select>

            <select id="filtro-estado">
                <option value="todas">Todas</option>
                <option value="activas">Activas</option>
                <option value="pasadas">Pasadas</option>
            </select>

        </div>
    </section>

    <section id="contenedor-reservas" class="contenedor-tarjetas">
        ${listaReservas}
    </section>
    `
    //Bloqueo los dias seleccionables anteriores a hoy en el input de la fecha
    const hoy = new Date().toISOString().split("T")[0];

    document.getElementById("fechaEntrada").min = hoy;
    document.getElementById("fechaSalida").min = hoy;
    pintarReservas(reservas)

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
        try {
            await ReservaAPI.crear(reserva)
            location.reload()
        } catch (error) {
            alert(error.message)
        }
    })
    // Función para pintar las reservas
    function pintarReservas(reservasAPintar) {
        let listaReservas = ""
        if (reservasAPintar.length == 0) {
            listaReservas = `
            <p class="mensaje-vacio">
                "No hay reservas que coincidan"
            </p>
            `
        } else {
            for (const reserva of reservasAPintar) {
                listaReservas += crearTarjetaReserva(reserva)
            }
        }
        document.getElementById("contenedor-reservas").innerHTML = listaReservas;
    }
    // Filtrar reservas

    const inputCliente = document.getElementById("filtro-cliente")
    const selectApartamento = document.getElementById("filtro-apartamento");
    const selectEstado = document.getElementById("filtro-estado");

    inputCliente.addEventListener("input", () => {
        aplicarFiltros();
    })
    selectApartamento.addEventListener("change", () => {
        aplicarFiltros();
    })
    selectEstado.addEventListener("change", () => {
        aplicarFiltros();
    })

    function aplicarFiltros() {

        let reservasFiltradas = reservas;
        const textoCliente = inputCliente.value.toLowerCase();
        const apartamentoSeleccionado = selectApartamento.value;
        const estadoSeleccionado = selectEstado.value;

        // filtro cliente
        if (textoCliente != "") {
            reservasFiltradas = reservasFiltradas.filter(reserva =>
                reserva.cliente.nombre.toLowerCase().includes(textoCliente)
            );
        }

        // filtro apartamento
        if (apartamentoSeleccionado != "") {
            reservasFiltradas = reservasFiltradas.filter(reserva =>
                reserva.apartamento.id == apartamentoSeleccionado
            );
        }

        // filtro estado
        if (estadoSeleccionado != "todas") {
            reservasFiltradas = reservasFiltradas.filter(reserva => {
                const fechaSalida = new Date(reserva.fechaSalida);
                fechaSalida.setHours(12, 0, 0, 0);
                const reservaActiva = fechaSalida >= new Date();
                let mostrarReserva = false;

                if (estadoSeleccionado == "activas") {
                    mostrarReserva = reservaActiva;
                }

                if (estadoSeleccionado == "pasadas") {
                    mostrarReserva = !reservaActiva;
                }
                return mostrarReserva;
            });
        }
        pintarReservas(reservasFiltradas);
    }

})