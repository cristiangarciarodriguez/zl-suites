export function crearTarjetaCliente(cliente) {
    return `
<a href="clienteDetalle.html?id=${cliente.id}"
    class="tarjeta tarjeta-enlace tarjeta-cliente">
    <h3>${cliente.nombre}</h3>
    <div class="datos-cliente">
        <div class="dato-cliente">
            <span>Email</span>
            <strong>${cliente.email}</strong>
        </div>
        <div class="dato-cliente">
            <span>Teléfono</span>
            <strong>${cliente.telefono}</strong>
        </div>
    </div>
</a>
`
}