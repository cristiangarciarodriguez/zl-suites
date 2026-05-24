export function crearTarjetaReserva(reserva) {

    const fechaEntrada = new Date(reserva.fechaEntrada)
        .toLocaleDateString("es-ES", {
            day: "numeric",
            month: "short",
            year: "numeric"
        });
    const fechaSalida = new Date(reserva.fechaSalida)
        .toLocaleDateString("es-ES", {
            day: "numeric",
            month: "short",
            year: "numeric"
        });
    return `
        <a href="reservaDetalle.html?id=${reserva.id}"
            class="tarjeta tarjeta-enlace">

            <h3>Reserva ${reserva.id}</h3>
            <p>Cliente: ${reserva.cliente.nombre}</p>
            <p>Apartamento: ${reserva.apartamento.numero}</p>
            <p>Entrada: ${fechaEntrada}</p>
            <p>Salida: ${fechaSalida}</p>
        </a>
    `;
}