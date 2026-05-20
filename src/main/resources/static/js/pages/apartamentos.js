import { crearBarraNavegacion } from "../components/navbar.js";

const URL_APARTAMENTOS = "http://localhost:8080/api/v1/apartamentos";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();

    const root = document.getElementById("root");

    const respuesta = await fetch(URL_APARTAMENTOS);
    const apartamentos = await respuesta.json();

    let listaApartamentos = "";

    if (apartamentos.length == 0) {
        listaApartamentos = `
            <p class="mensaje-vacio">
                No hay apartamentos registrados
            </p>
        `;
    } else {
        for (const apartamento of apartamentos) {
            listaApartamentos += `
                <article class="tarjeta">
                    <h3>Apartamento ${apartamento.numero}</h3>
                    <p>Capacidad:${apartamento.capacidad}</p>
                    <p>Precio:${apartamento.precioNoche} €</p>
                    <div class="acciones-tarjeta">
                        <button class="boton-editar"data-id="${apartamento.id}">Editar</button>
                        <button class="boton-eliminar"data-id="${apartamento.id}">Eliminar</button>
                    </div>
                </article>
            `;
        }
    }

    root.innerHTML = `
        <section class="hero">
            <h2>Apartamentos</h2>
            <p>Consulta, crea y gestiona los apartamentos disponibles.</p>
        </section>

        <section class="formulario">
            <h3>Nuevo apartamento</h3>
            <form id="form-apartamento">
                <input type="number" id="numero" placeholde r= "Número de apartamento">
                <input type="number" id="capacidad" placeholder="Capacidad">
                <input type="number" id="precioNoche" placeholder="Precio por noche">
                <button type="submit">Guardar apartamento</button>
            </form>
        </section>

        <section class="contenedor-tarjetas">
            ${listaApartamentos}
        </section>
    `;
});