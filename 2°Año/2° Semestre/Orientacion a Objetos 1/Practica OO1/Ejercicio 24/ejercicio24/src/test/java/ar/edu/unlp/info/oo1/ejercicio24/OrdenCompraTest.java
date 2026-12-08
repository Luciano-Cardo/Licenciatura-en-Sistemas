package ar.edu.unlp.info.oo1.ejercicio24;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrdenCompraTest {

	private OrdenCompra orden;

	@BeforeEach
	void setUp() {
		orden = new OrdenCompra(LocalDate.now(), "Calle 1", 0);
	}

	private void agregarProductos(int cantidad, double costoCadaUno) {
		for (int i = 0; i < cantidad; i++) {
			orden.agregarProducto(new Producto("Producto " + i, "Reciclable", costoCadaUno, false));
		}
	}

	@Test
	void sinProductosCuestaCero() {
		assertEquals(0, orden.calcularCosto(), 0.001);
	}

	@Test
	void conUnProductoNoTieneDescuento() {
		agregarProductos(1, 1000);
		assertEquals(1000, orden.calcularCosto(), 0.001);
	}

	@Test
	void borde_conCuatroProductosNoTieneDescuento() {
		agregarProductos(4, 1000);
		assertEquals(4000, orden.calcularCosto(), 0.001);
	}

	@Test
	void borde_conCincoProductosTieneDescuento() {
		agregarProductos(5, 1000);
		assertEquals(4500, orden.calcularCosto(), 0.001);
	}

	@Test
	void conSeisProductosTieneDescuento() {
		agregarProductos(6, 1000);
		assertEquals(5400, orden.calcularCosto(), 0.001);
	}

	@Test
	void conMuchosProductosTieneDescuento() {
		agregarProductos(20, 100);
		assertEquals(1800, orden.calcularCosto(), 0.001);
	}

	@Test
	void elDescuentoSeCalculaSobreElTotalConProductosDeDistintoCosto() {
		orden.agregarProducto(new Producto("A", "Reciclable", 100, false));
		orden.agregarProducto(new Producto("B", "Reciclable", 200, false));
		orden.agregarProducto(new Producto("C", "Reciclable", 300, false));
		orden.agregarProducto(new Producto("D", "Reciclable", 400, false));
		orden.agregarProducto(new Producto("E", "Reciclable", 500, false));
		assertEquals(1350, orden.calcularCosto(), 0.001);
	}
}