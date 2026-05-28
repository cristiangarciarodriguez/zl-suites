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

    //Creo lista de servicios contratados
    let htmlServiciosContratados = "";
    if (serviciosReserva.length == 0) {
        htmlServiciosContratados = `
        <p class="mensaje-vacio">
            No hay servicios contratados
        </p>
    `;
    } else {
        for (const servicio of serviciosReserva) {
            htmlServiciosContratados += `
            <li>
                ${servicio.nombre}
                (${servicio.precio} €)
            </li>
        `;
        }
    }

    //Creo los checkbox de los servicios extras
    let checkboxServicios = ""
    let servicioMarcado = false;
    let checked = "";

    for (const servicio of servicios) {
        servicioMarcado = false
        checked = ""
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
    // Formateo la fecha que muestro
    const fechaEntrada = new Date(reserva.fechaEntrada)
        .toLocaleDateString("es-ES", {
            day: "numeric",
            month: "short",
            year: "numeric"
        });

    const fechaSalida = new Date(reserva.fechaSalida)
        .toLocaleDateString("es-ES", {
            day: "numeric",
            month: "short",
            year: "numeric"
        });

    root.innerHTML = `
    <section class="hero">
        <h2>Reserva ${reserva.id}</h2>
        <p>Detalle y edición de la reserva.</p>
    </section>

    <section class="formulario">
        <h3>Información de la reserva</h3>

        <div class="detalle-reserva">
            <p><strong>Cliente:</strong>
                <a href="clienteDetalle.html?id=${reserva.cliente.id}">
                    ${reserva.cliente.nombre}
                </a>
            </p>
            <p><strong>Apartamento:</strong>
                <a href="apartamentoDetalle.html?id=${reserva.apartamento.id}">
                    Apartamento ${reserva.apartamento.numero}
                </a>
            </p>
            <p><strong>Entrada:</strong> ${fechaEntrada}</p>
            <p><strong>Salida:</strong> ${fechaSalida}</p>
            <p><strong>Huéspedes:</strong> ${reserva.numeroHuespedes}</p>
            <p><strong>Precio total:</strong> ${reserva.precioTotal} €</p>
        </div>

        <h4>Servicios contratados:</h4>

        <ul class="lista-servicios">
            ${htmlServiciosContratados}
        </ul>
    </section>

    <section class="formulario form-detalle-reserva">
        <h3>Editar reserva</h3>

        <div class="campo-formulario">
            <label for="fechaEntrada">Fecha de entrada</label>
            <input type="date" id="fechaEntrada" value="${reserva.fechaEntrada}">
        </div>

        <div class="campo-formulario">
            <label for="fechaSalida">Fecha de salida</label>
            <input type="date"id="fechaSalida" value="${reserva.fechaSalida}">
        </div>

        <div class="campo-formulario">
            <label for="numeroHuespedes">Número de huéspedes</label>
            <input type="number" id="numeroHuespedes" value="${reserva.numeroHuespedes}" min="1">
        </div>

        <div class="contenedor-servicios">
            <h4>Modificar servicios extra</h4>
            ${checkboxServicios}
        </div>
        <div class="acciones-reserva">
            <button id="boton-guardar">Guardar cambios</button>
            <button id="boton-eliminar">Eliminar reserva</button>
        </div>
    </section>
`;

    //Actualizo reserva
    const botonGuardar = document.getElementById("boton-guardar")
    botonGuardar.addEventListener("click", async () => {
        const checkboxes = document.querySelectorAll(".checkbox-servicio-extra")
        let serviciosSeleccionados = []

        for (const checkbox of checkboxes) {
            if (checkbox.checked) {
                serviciosSeleccionados.push({
                    "id": checkbox.value
                })
            }
        }

        const reservaActualizada = {
            "fechaEntrada": document.getElementById("fechaEntrada").value,
            "fechaSalida": document.getElementById("fechaSalida").value,
            "numeroHuespedes": document.getElementById("numeroHuespedes").value,
            "cliente": {
                "id": reserva.cliente.id
            },
            "apartamento": {
                "id": reserva.apartamento.id
            },
            "servicios": serviciosSeleccionados
        }
        try {
            await ReservaAPI.actualizar(reservaActualizada, idReserva)
            location.reload()
        } catch (error) {
            alert(error.message)
        }
    })

    //Eliminar reserva
    const botonEliminar = document.getElementById("boton-eliminar")
    botonEliminar.addEventListener("click", async () => {
        const confirmar = confirm("¿Seguro que quieres eliminar la reserva?")
        if (confirmar) {
            await ReservaAPI.eliminar(idReserva)
            window.location.href = "reservas.html"
        }
    })
})