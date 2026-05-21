export function crearTarjetaReserva(reserva) {
    return `
        <a href="reservaDetalle.html?id=${reserva.id}"
           class="tarjeta tarjeta-enlace">

            <h3>Reserva ${reserva.id}</h3>
            <p>Cliente: ${reserva.cliente.nombre}</p>
            <p>Apartamento: ${reserva.apartamento.numero}</p>
            <p>Entrada: ${reserva.fechaEntrada}</p>
            <p>Salida: ${reserva.fechaSalida}</p>
        </a>
    `;
}