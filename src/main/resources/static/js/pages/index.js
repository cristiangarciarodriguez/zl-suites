import { crearBarraNavegacion } from "../components/navbar.js";

document.addEventListener('DOMContentLoaded', async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const root = document.getElementById("root");

    root.innerHTML = `
    <section class="hero">

            <h2>Panel de Gestión</h2>

            <p>
                Gestiona apartamentos, reservas,
                clientes y servicios extra.
            </p>

        </section>

        <section class="contenedor-tarjetas">

            <a class="tarjeta tarjeta-enlace" href="apartamentos.html">
                <h3>Apartamentos</h3>
                <p>Gestiona apartamentos disponibles</p>
            </a>

            <a class="tarjeta tarjeta-enlace" href="reservas.html">
                <h3>Reservas</h3>
                <p>Consulta y crea reservas</p>
            </a>

            <a class="tarjeta tarjeta-enlace" href="clientes.html">
                <h3>Clientes</h3>
                <p>Administra clientes</p>
            </a>

            <a class="tarjeta tarjeta-enlace" href="servicios.html">
                <h3>Servicios</h3>
                <p>Gestiona servicios extra</p>
            </a>

        </section>
    `
})