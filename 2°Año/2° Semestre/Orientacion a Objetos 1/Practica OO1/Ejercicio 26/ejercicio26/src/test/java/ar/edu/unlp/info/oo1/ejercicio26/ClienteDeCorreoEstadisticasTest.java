package ar.edu.unlp.info.oo1.ejercicio26;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClienteDeCorreoEstadisticasTest {

	private ClienteDeCorreo cliente;
	private Carpeta inbox;
	private Carpeta trabajo;

	@BeforeEach
	void setUp() {
		inbox = new Carpeta("inbox");
		trabajo = new Carpeta("trabajo");
		cliente = new ClienteDeCorreo(inbox);
		cliente.agregarCarpeta(trabajo);
	}

	@Test
	void sinEmailsElTotalEsCero() {
		assertEquals(0, cliente.cantidadTotalDeEmails());
	}

	@Test
	void cuentaLosEmailsDelInbox() {
		cliente.recibir(new Email("Hola", "Buen dia"));
		cliente.recibir(new Email("Chau", "Hasta luego"));
		assertEquals(2, cliente.cantidadTotalDeEmails());
	}

	@Test
	void sumaLosEmailsDeTodasLasCarpetas() {
		cliente.recibir(new Email("Hola", "Buen dia"));
		trabajo.agregarEmail(new Email("Reunion", "Viernes"));
		trabajo.agregarEmail(new Email("Informe", "Adjunto"));
		assertEquals(3, cliente.cantidadTotalDeEmails());
	}

	@Test
	void moverUnEmailNoCambiaElTotal() {
		Email email = new Email("Hola", "Buen dia");
		cliente.recibir(email);
		cliente.mover(email, inbox, trabajo);
		assertEquals(1, cliente.cantidadTotalDeEmails());
		assertEquals(0, inbox.cantidadDeEmails());
		assertEquals(1, trabajo.cantidadDeEmails());
	}

	@Test
	void unEmailRecibidoSinFechaQuedaConLaFechaDeHoy() {
		Email email = new Email("Hola", "Buen dia");
		cliente.recibir(email);
		assertEquals(LocalDate.now(), email.getFechaDeRecepcion());
	}
}
