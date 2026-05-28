import { crearBarraNavegacion } from "../components/navbar.js";
import { ServicioExtraAPI } from "../api/servicioExtraAPI.js";

document.addEventListener("DOMContentLoaded", async () => {

    document.getElementById("navbar").innerHTML = crearBarraNavegacion();
    const root = document.getElementById("root");

    const servicios = await ServicioExtraAPI.obtenerTodos();

    let listaServicios = "";

    if (servicios.length == 0) {
        listaServicios = `
            <p class="mensaje-vacio"> No hay servicios extra registrados</p>
        `;
    } else {
        for (const servicio of servicios) {
            listaServicios += `
    <article class="tarjeta">

        <h3>${servicio.nombre}</h3>
        <p class="precio-servicio">Precio: ${servicio.precio} €</p>

        <div class="acciones-tarjeta">
            <button class="boton-editar" data-id="${servicio.id}">
                Editar
            </button>

            <button class="boton-eliminar" data-id="${servicio.id}">
                Eliminar
            </button>
        </div>

        <div class="formulario-edicion-servicio oculto">
            <input type="text" class="input-servicio-nombre" value="${servicio.nombre}">
            <input type="number" class="input-servicio-precio" value="${servicio.precio}">
            <button class="boton-guardar" data-id="${servicio.id}">Guardar cambios</button>
        </div>
    </article>
`;
        }
    }

    root.innerHTML = `
    <section class="hero">
        <h2>Servicios Extra</h2>
        <p>Gestiona los servicios adicionales disponibles para las reservas.</p>
    </section>

    <section class="formulario">
        <h3>Nuevo servicio</h3>
        <form id="form-servicio">
            <input type="text" id="nombre" placeholder="Nombre del servicio">
            <input type="number" id="precio" placeholder="Precio">
            <button type="submit"> Guardar servicio </button>
        </form>
    </section>

    <section class="contenedor-tarjetas">
    ${listaServicios}
    </section>
`;
    // Creo nuevo servicio desde formulario
    const formulario = document.getElementById("form-servicio")

    formulario.addEventListener("submit", async (event) => {
        event.preventDefault();

        const servicio = {
            "nombre": document.getElementById("nombre").value,
            "precio": document.getElementById("precio").value,
        }

        try {
            await ServicioExtraAPI.crear(servicio);
            location.reload()
        } catch (error) {
            alert(error.message)
        }
    })

    //Listener boton eliminar
    const botonesEliminar = document.querySelectorAll(".boton-eliminar")

    for (const boton of botonesEliminar) {
        boton.addEventListener("click", async () => {
            const id = boton.dataset.id;
            try {
                await ServicioExtraAPI.eliminar(id);
                location.reload();
            } catch (error) {
                alert(error.message)
            }
        })
    }

    const botonesEditar = document.querySelectorAll(".boton-editar");

    for (const boton of botonesEditar) {
        boton.addEventListener("click", () => {
            const tarjeta = boton.closest(".tarjeta");
            const formularioEdicion = tarjeta.querySelector(".formulario-edicion-servicio");
            formularioEdicion.classList.toggle("oculto");
        });
    }

    // Actualizo servicio extra
    const botonesGuardarCambios = document.querySelectorAll(".boton-guardar");

    for (const boton of botonesGuardarCambios) {
        boton.addEventListener("click", async () => {
            const idServicio = boton.dataset.id;
            const tarjetaServicioSeleccionado = boton.closest(".tarjeta")

            const servicio = {
                "nombre": tarjetaServicioSeleccionado.querySelector(".input-servicio-nombre").value,
                "precio": tarjetaServicioSeleccionado.querySelector(".input-servicio-precio").value
            }
            try {
                await ServicioExtraAPI.actualizar(servicio, idServicio)
                location.reload()
            } catch (error) {
                alert(error.message)
            }
        })
    }
})