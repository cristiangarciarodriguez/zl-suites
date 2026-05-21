import { crearBarraNavegacion } from "../components/navbar.js";
import { ClienteAPI } from "../api/clienteAPI.js";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const root = document.getElementById("root")

    const clientes = await ClienteAPI.obtenerTodos();

    let listaClientes = "";

    if (clientes.length == 0) {
        listaClientes = `
        <p class="mensaje-vacio"> No hay servicios extra registrados</p>`
    } else {
        // Creo la tarjeta de cada cliente con informacion básica
        for (const cliente of clientes) {
            listaClientes += `
            <a href="clienteDetalle.html?id=${cliente.id}" class="tarjeta tarjeta-enlace">
                <h3>${cliente.nombre}</h3>
                <p>Email: ${cliente.email}</p>
                <p>Teléfono: ${cliente.telefono}</p>
            </a>
            `
        }
    }

    root.innerHTML = `
    <section class="hero">
        <h2>Clientes</h2>
        <p>Gestiona los clientes registradosen ZL Suites.</p>
    </section>

    <section class="formulario">
        <h3>Nuevo cliente</h3>
        <form id="form-cliente">
            <input type="text" id="nombre" placeholder="Nombre">
            <input type="email" id="email" placeholder="Correo electrónico">
            <input type="text" id="telefono" placeholder="Teléfono">
            <button type="submit">Guardar cliente</button>
        </form>
    </section>

    <section class="contenedor-tarjetas">
    ${listaClientes}
    </section>
    `

    //Creo nuevo cliente desde formulario
    const formulario = document.getElementById("form-cliente")
    formulario.addEventListener("submit", async (event) => {
        event.preventDefault()

        let cliente = {
            "nombre": document.getElementById("nombre").value,
            "email": document.getElementById("email").value,
            "telefono": document.getElementById("telefono").value,
        }
        await ClienteAPI.crear(cliente);
        location.reload()
    })
})