import { crearBarraNavegacion } from "../components/navbar.js";
import { ApartamentoAPI } from "../api/apartamentoAPI.js";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const root = document.getElementById("root");

    const apartamentos = await ApartamentoAPI.obtenerTodos()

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
    <article class="tarjeta tarjeta-apartamento">
        <h3>Apartamento ${apartamento.numero}</h3>
        <div class="datos-tarjeta">
            <div>
                <span>Capacidad</span>
                <strong>${apartamento.capacidad}</strong>
            </div>
            <div>
                <span>Precio/noche</span>
                <strong>${apartamento.precioNoche} €</strong>
            </div>
        </div>
        <div class="acciones-tarjeta">
            <a class="boton-editar" href="apartamentoDetalle.html?id=${apartamento.id}">Editar</a>
            <button class="boton-eliminar" data-id="${apartamento.id}">Eliminar</button>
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
                <input type="number" id="numero" placeholder= "Número de apartamento">
                <input type="number" id="capacidad" placeholder="Capacidad">
                <input type="number" id="precioNoche" placeholder="Precio por noche">
                <button type="submit">Guardar apartamento</button>
            </form>
        </section>

        <section class="contenedor-tarjetas">
            ${listaApartamentos}
        </section>
    `;

    const formulario = document.getElementById("form-apartamento")

    formulario.addEventListener("submit", async (event) => {
        event.preventDefault();

        const apartamento = {
            "numero": document.getElementById("numero").value,
            "capacidad": document.getElementById("capacidad").value,
            "precioNoche": document.getElementById("precioNoche").value
        }

        try {
            await ApartamentoAPI.crear(apartamento);
            location.reload()
        } catch (error) {
            alert(error.message)
        }

    })

    const botonesEliminar = document.querySelectorAll(".boton-eliminar")

    for (const boton of botonesEliminar) {
        boton.addEventListener("click", async () => {
            const id = boton.dataset.id;
            try {
                await ApartamentoAPI.eliminar(id);
                location.reload();
            } catch (error) {
                alert(error.message)
            }
        })
    }
});