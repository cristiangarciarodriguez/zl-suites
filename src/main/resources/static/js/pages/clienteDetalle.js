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
    <section class="hero">
        <h2>${cliente.nombre}</h2>
        <p>Detalle del cliente y reservas asociadas.</p>
    </section>

    <section class="formulario">
        <h3>Datos del cliente</h3>

        <form id="form-cliente">
            <input type="text" id="nombre" placeholder="Nombre y apellidos" value="${cliente.nombre}">
            <input type="email" id="email" placeholder="Correo electrónico" value="${cliente.email}">
            <input type="text" id="telefono" placeholder="Teléfono" value="${cliente.telefono}">

            <button type="submit">Guardar cambios</button>
            <button id="boton-eliminar">Eliminar cliente</button>
        </form>
    </section>

    <section class="hero">
        <h3>Reservas de ${cliente.nombre}</h3>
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

        await ClienteAPI.actualizar(cliente, idCliente);
        location.reload()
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
