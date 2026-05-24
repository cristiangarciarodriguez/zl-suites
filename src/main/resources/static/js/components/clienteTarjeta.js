export function crearTarjetaCliente(cliente) {
    return `
    <a href="clienteDetalle.html?id=${cliente.id}" class="tarjeta tarjeta-enlace">
        <h3>${cliente.nombre}</h3>
        <p>Email: ${cliente.email}</p>
        <p>Teléfono: ${cliente.telefono}</p>
    </a>
    `
}