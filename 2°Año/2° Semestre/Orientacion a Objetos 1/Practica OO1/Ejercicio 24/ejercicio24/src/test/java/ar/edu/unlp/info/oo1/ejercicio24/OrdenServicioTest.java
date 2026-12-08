package ar.edu.unlp.info.oo1.ejercicio24;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrdenServicioTest {

	private Tecnico tecnico;
	private Producto producto;

	@BeforeEach
	void setUp() {
		tecnico = new Tecnico("Lucia Iraola", "Instalaciones solares", 1000);
		producto = new Producto("Calefon solar", "Reciclable", 5000, false);
	}

	private OrdenServicio servicioDe(int horas) {
		OrdenServicio orden = new OrdenServicio(LocalDate.now(), "Calle 1", "instalacion", horas);
		orden.agregarProducto(producto);
		orden.agregarTecnico(tecnico);
		return orden;
	}

	@Test
	void sinHorasCuestaSoloLosProductos() {
		assertEquals(5000, servicioDe(0).calcularCosto(), 0.001);
	}

	@Test
	void conPocasHorasNoTieneDescuento() {
		assertEquals(10000, servicioDe(5).calcularCosto(), 0.001);
	}

	@Test
	void borde_conNueveHorasNoTieneDescuento() {
		assertEquals(14000, servicioDe(9).calcularCosto(), 0.001);
	}

	@Test
	void borde_conDiezHorasNoTieneDescuento() {
		assertEquals(15000, servicioDe(10).calcularCosto(), 0.001);
	}

	@Test
	void borde_conOnceHorasTieneDescuento() {
		assertEquals(14400, servicioDe(11).calcularCosto(), 0.001);
	}

	@Test
	void conMuchasHorasTieneDescuento() {
		assertEquals(22500, servicioDe(20).calcularCosto(), 0.001);
	}

	@Test
	void sinTecnicosNiProductosCuestaCero() {
		OrdenServicio orden = new OrdenServicio(LocalDate.now(), "Calle 1", "revision", 12);
		assertEquals(0, orden.calcularCosto(), 0.001);
	}

	@Test
	void conVariosTecnicosSumaElValorHoraDeCadaUno() {
		OrdenServicio orden = new OrdenServicio(LocalDate.now(), "Calle 1", "instalacion", 4);
		orden.agregarTecnico(new Tecnico("Ana", "Electricidad", 1000));
		orden.agregarTecnico(new Tecnico("Beto", "Plomeria", 2000));
		assertEquals(12000, orden.calcularCosto(), 0.001);
	}

	@Test
	void elDescuentoAlcanzaTambienAlCostoDeLosProductos() {
		OrdenServicio orden = new OrdenServicio(LocalDate.now(), "Calle 1", "instalacion", 20);
		orden.agregarProducto(producto);
		assertEquals(4500, orden.calcularCosto(), 0.001);
	}
}