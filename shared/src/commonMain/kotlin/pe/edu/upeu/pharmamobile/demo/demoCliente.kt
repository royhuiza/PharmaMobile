package pe.edu.upeu.pharmamobile.demo

import pe.edu.upeu.pharmamobile.domain.model.Cliente

fun probarCliente(){
    val cliente= Cliente(
        Id = 1L,
        nombre = "Farmacia Nueva Vida",
        correo ="ventas@gmail.com",
        telefono = null
    )
    println(cliente.obtenerTelefono())
}