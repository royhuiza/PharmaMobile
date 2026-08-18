package pe.edu.upeu.pharmamobile.domain.model

data class Pedido (
    val Id: Long,
    val cliente: Cliente,
    val detalles: List<DetallePedido>
)