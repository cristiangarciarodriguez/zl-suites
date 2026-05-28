import { crearBarraNavegacion } from "../components/navbar.js";
import { ClienteAPI } from "../api/clienteAPI.js";
import { crearTarjetaReserva } from "../components/reservaTarjeta.js";


document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const parametros = new URLSearchParams(window.location.search);
    const idCliente = parametros.get("id")
    const root = document.getElementById("root");

    const cliente = await ClienteAPI.obtenerPorId(idCliente);
    const reservas = await ClienteAPI.obtenerReservas(idCliente);

    document.title = `${cliente.nombre}`

    let htmlReservas = "";
    if (reservas.length == 0) {

        htmlReservas = `
                <p class="mensaje-vacio">Este cliente no tiene reservas.
                </p>`
    } else {
        for (const reserva of reservas) {
            htmlReservas += crearTarjetaReserva(reserva);
        }
    }

    root.innerHTML = `
    <section class="panel-cliente">

        <div class="cliente-header">
            <div class="icono-cliente">👤</div>

            <div class="cliente-info">
                <h2>${cliente.nombre}</h2>

                <div class="resumen-cliente">
                    <div class="resumen-card">
                        <span>Email</span>
                        <strong>${cliente.email}</strong>
                    </div>

                    <div class="resumen-card">
                        <span>Teléfono</span>
                        <strong>${cliente.telefono}</strong>
                    </div>

                    <div class="resumen-card">
                        <span>Reservas</span>
                        <strong>${reservas.length}</strong>
                    </div>
                </div>
            </div>
        </div>

        <div class="separador"></div>

        <h3>Editar datos del cliente</h3>

        <form id="form-cliente" class="form-cliente-detalle">
            <div class="campo-formulario">
                <label for="nombre">Nombre y apellidos</label>
                <input type="text" id="nombre" value="${cliente.nombre}">
            </div>

            <div class="campo-formulario">
                <label for="email">Correo electrónico</label>
                <input type="email" id="email" value="${cliente.email}">
            </div>

            <div class="campo-formulario">
                <label for="telefono">Teléfono</label>
                <input type="text" id="telefono" value="${cliente.telefono}">
            </div>

            <button type="submit">Guardar cambios</button>
            <button type="button" id="boton-eliminar" class="boton-eliminar">
                Eliminar cliente
            </button>
        </form>

    </section>

    <section class="cabecera-reservas-cliente">
        <h2>Reservas del cliente</h2>
    </section>

    <section class="contenedor-tarjetas">
        ${htmlReservas}
    </section>
`;

    // Actualizo el cliente desde el formulario

    const formulario = document.getElementById("form-cliente");

    formulario.addEventListener("submit", async (event) => {
        event.preventDefault()

        const cliente = {
            nombre: document.getElementById("nombre").value,
            email: document.getElementById("email").value,
            telefono: document.getElementById("telefono").value,
        }
        try {
            await ClienteAPI.actualizar(cliente, idCliente);
            location.reload()
        } catch (error) {
            alert(error.message)
        }
    })

    //ELiminar cliente
    const botonEliminar = document.getElementById("boton-eliminar");
    botonEliminar.addEventListener("click", async () => {
        const confirmar = confirm("¿Seguro que quieres eliminar este cliente?");
        if (confirmar) {
            try {
                await ClienteAPI.eliminar(idCliente);
                window.location.href = "clientes.html";
            } catch (error) {
                alert(error.message)
            }
        }
    });
})
