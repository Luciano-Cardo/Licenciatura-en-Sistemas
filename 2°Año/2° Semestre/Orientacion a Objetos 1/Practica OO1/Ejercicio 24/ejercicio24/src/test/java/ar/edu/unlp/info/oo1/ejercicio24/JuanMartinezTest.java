package ar.edu.unlp.info.oo1.ejercicio24;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JuanMartinezTest {

	private Usuario juan;
	private OrdenCompra compra;
	private OrdenServicio servicio;

	@BeforeEach
	void setUp() {
		juan = new Usuario("Juan Martinez", "Larrea 5800, Mar del Plata");

		Producto panelSolar = new Producto("Panel solar", "Reciclable", 35000, false);
		Producto compostera = new Producto("Compostera", "Biodegradable", 8000, true);
		compra = new OrdenCompra(LocalDate.now(), juan.getDomicilio(), 0);
		compra.agregarProducto(panelSolar);
		compra.agregarProducto(compostera);

		Producto calefon = new Producto("Calefon solar", "Reciclable", 50000, false);
		Tecnico lucia = new Tecnico("Lucia Iraola", "Instalaciones solares", 4500);
		servicio = new OrdenServicio(LocalDate.now(), juan.getDomicilio(), "instalacion de calefon solar", 5);
		servicio.agregarProducto(calefon);
		servicio.agregarTecnico(lucia);

		juan.agregarOrden(compra);
		juan.agregarOrden(servicio);
	}

	@Test
	void juanTieneSusDosOrdenes() {
		assertEquals(2, juan.getOrdenes().size());
		assertTrue(juan.getOrdenes().contains(compra));
		assertTrue(juan.getOrdenes().contains(servicio));
	}

	@Test
	void lasOrdenesTienenElDomicilioDeJuan() {
		assertEquals("Larrea 5800, Mar del Plata", compra.getDomicilio());
		assertEquals("Larrea 5800, Mar del Plata", servicio.getDomicilio());
	}

	@Test
	void laOrdenDeCompraCuesta43000() {
		assertEquals(43000, compra.calcularCosto(), 0.001);
	}

	@Test
	void laOrdenDeServicioCuesta72500() {
		assertEquals(72500, servicio.calcularCosto(), 0.001);
	}

	@Test
	void ningunaDeLasDosTieneDescuento() {
		assertEquals(2, compra.getProductos().size());
		assertEquals(5, servicio.getHoras());
	}
}