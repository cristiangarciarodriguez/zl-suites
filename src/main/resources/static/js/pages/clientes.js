import { crearBarraNavegacion } from "../components/navbar.js";
import { ClienteAPI } from "../api/clienteAPI.js";
import { crearTarjetaCliente } from "../components/clienteTarjeta.js";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const root = document.getElementById("root")

    const clientes = await ClienteAPI.obtenerTodos();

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

    <section class="hero">
        <h3>Lista de clientes</h3>
        <input type="text" id="buscador-clientes" placeholder="Buscar por nombre / mail / teléfono">
    </section>

    <section id="contenedor-clientes" class="contenedor-tarjetas">
    </section>
    `
    pintarClientes(clientes, false);

    //Creo nuevo cliente desde formulario
    const formulario = document.getElementById("form-cliente")
    formulario.addEventListener("submit", async (event) => {
        event.preventDefault()

        let cliente = {
            "nombre": document.getElementById("nombre").value,
            "email": document.getElementById("email").value,
            "telefono": document.getElementById("telefono").value,
        }
        try {
            await ClienteAPI.crear(cliente);
            location.reload()
        } catch (error) {
            alert(error.message)
        }
    })


    function pintarClientes(clientesAPintar, inputBusquedaUtilizado = false) {
        let listaClientes = ""
        if (clientesAPintar.length == 0) {
            if (inputBusquedaUtilizado) {
                listaClientes =
                    `<p class="mensaje-vacio">No hay clientes que coincidan con la búsqueda</p>`
            } else {
                listaClientes =
                    `<p class="mensaje-vacio"> No hay clientes registrados</p>`
            }
        } else {
            for (const cliente of clientesAPintar) {
                listaClientes += crearTarjetaCliente(cliente)
            }
        }
        document.getElementById("contenedor-clientes").innerHTML = listaClientes;
    }

    // Filtrar clientes

    const inputFiltrar = document.getElementById("buscador-clientes");

    inputFiltrar.addEventListener("input", () => {

        let textoInput = inputFiltrar.value.toLowerCase();

        const clientesFiltrados = []
        for (const cliente of clientes) {
            if (cliente.nombre.toLowerCase().includes(textoInput) ||
                cliente.email.toLowerCase().includes(textoInput) ||
                cliente.telefono.includes(textoInput)
            ) {
                clientesFiltrados.push(cliente);
            }
        }
        pintarClientes(clientesFiltrados, true)
    })
})