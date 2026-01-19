package test;

import java.time.LocalDate;

import modelos.Carrito;
import modelos.Cliente;
import modelos.Producto;
import modelos.Supermercado;

public class TestGeneral {

	public static void main(String[] args) {
		// Crear cliente y productos
        Supermercado.agregarCliente("Juan", 12345678L, "Av. Siempre Viva 123");
        Cliente cli = Supermercado.traerCliente(1);
        Supermercado.agregarProducto("Pan", 100);
        Producto pan = Supermercado.traerProducto(1);

        // Crear carrito
        Supermercado.agregarCarrito(LocalDate.now(), LocalTime.now(), cli);
        Carrito carrito = Supermercado.traerCarrito(1);
        carrito.agregarItem(pan, 3); // 3 panes

        // Calcular totales
        System.out.println("Total cliente: " + Supermercado.calcularTotal(cli));
        System.out.println("Total hoy: " + Supermercado.calcularTotal(LocalDate.now()));
        System.out.println("Total mes: " + Supermercado.calcularTotal(LocalDate.now().getMonthValue(),
                                                              LocalDate.now().getYear()));

	}

}
