package pe.edu.upeu.pharmamobile.domain.model

class DetallePedido(
    val producto: Producto,
    val cantidad: Int
){
    init {
        require(value = cantidad > 0)
    "La cantidad debe ser mayor que cero"
    }
    fun subtotal(): Double{
        return producto.precio*cantidad
    }
}