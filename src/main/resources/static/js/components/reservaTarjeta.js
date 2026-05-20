export function crearTarjetaReserva(reserva) {
    return `
        <article class="tarjeta">
            <h3>Reserva ${reserva.id}</h3>

            <p>Reserva a nombre de: ${reserva.cliente.nombre}</p>
            <p>Entrada: ${reserva.fechaEntrada}</p>
            <p>Salida: ${reserva.fechaSalida}</p>
            <p>Total: ${reserva.precioTotal} €</p>
        </article>
    `;
}