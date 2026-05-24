export function crearTarjetaReserva(reserva) {

    const fechaEntradaDate = new Date(reserva.fechaEntrada);
    const fechaSalidaDate = new Date(reserva.fechaSalida);

    const fechaEntrada = fechaEntradaDate
        .toLocaleDateString("es-ES", {
            day: "numeric",
            month: "short",
            year: "numeric"
        });

    const fechaSalida = fechaSalidaDate
        .toLocaleDateString("es-ES", {
            day: "numeric",
            month: "short",
            year: "numeric"
        });

    fechaSalidaDate.setHours(12, 0, 0, 0);
    let claseEstado = "reserva-activa";
    const ahora = new Date();

    if (fechaSalidaDate < ahora) {
        claseEstado = "reserva-pasada";
    }

    return `
        <a href="reservaDetalle.html?id=${reserva.id}"
            class="tarjeta tarjeta-enlace ${claseEstado}">

            <h3>Reserva ${reserva.id}</h3>
            <p>Cliente: ${reserva.cliente.nombre}</p>
            <p>Apartamento: ${reserva.apartamento.numero}</p>
            <p>Entrada: ${fechaEntrada}</p>
            <p>Salida: ${fechaSalida}</p>
        </a>
    `;
}