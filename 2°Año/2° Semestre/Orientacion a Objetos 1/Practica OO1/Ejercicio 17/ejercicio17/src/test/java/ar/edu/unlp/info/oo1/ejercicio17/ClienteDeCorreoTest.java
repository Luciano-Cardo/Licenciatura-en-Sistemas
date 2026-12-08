package ar.edu.unlp.info.oo1.ejercicio17;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClienteDeCorreoTest {
	private ClienteDeCorreo cliente;
	private Carpeta inbox;
	private Carpeta trabajo;
	private Email e1;
	private Email e2;

	@BeforeEach
	void setUp() {
		inbox = new Carpeta("inbox");
		trabajo = new Carpeta("trabajo");
		cliente = new ClienteDeCorreo(inbox);
		cliente.agregarCarpeta(trabajo);
		e1 = new Email("Hola", "Buen dia");
		e2 = new Email("Reunion", "Viernes a las 10");
	}

	@Test
	void recibirGuardaElEmailEnElInbox() {
		cliente.recibir(e1);
		assertTrue(inbox.getEmails().contains(e1));
		assertEquals(0, trabajo.getEmails().size());
	}

	@Test
	void espacioOcupadoSinEmailsEsCero() {
		assertEquals(0, cliente.espacioOcupado());
	}

	@Test
	void espacioOcupadoSumaTodasLasCarpetas() {
		cliente.recibir(e1);
		trabajo.agregarEmail(e2);
		assertEquals(e1.tamaño() + e2.tamaño(), cliente.espacioOcupado());
	}

	@Test
	void espacioOcupadoIncluyeAdjuntos() {
		e1.agregarAdjunto(new Archivo("a.txt"));
		cliente.recibir(e1);
		assertEquals(17, cliente.espacioOcupado());
	}

	@Test
	void moverCambiaElEmailDeCarpeta() {
		cliente.recibir(e1);
		cliente.mover(e1, inbox, trabajo);
		assertEquals(0, inbox.getEmails().size());
		assertTrue(trabajo.getEmails().contains(e1));
	}

	@Test
	void moverNoModificaElEspacioOcupado() {
		cliente.recibir(e1);
		int antes = cliente.espacioOcupado();
		cliente.mover(e1, inbox, trabajo);
		assertEquals(antes, cliente.espacioOcupado());
	}

	@Test
	void buscarSinEmailsRetornaNull() {
		assertNull(cliente.buscar("Hola"));
	}

	@Test
	void buscarEncuentraEmailEnElInbox() {
		cliente.recibir(e1);
		assertSame(e1, cliente.buscar("Hola"));
	}

	@Test
	void buscarEncuentraEmailEnOtraCarpeta() {
		cliente.recibir(e1);
		trabajo.agregarEmail(e2);
		assertSame(e2, cliente.buscar("Viernes"));
	}

	@Test
	void buscarSinCoincidenciaRetornaNull() {
		cliente.recibir(e1);
		trabajo.agregarEmail(e2);
		assertNull(cliente.buscar("xyz"));
	}

	@Test
	void buscarRetornaElDeLaPrimeraCarpeta() {
		Email igual = new Email("Hola otra vez", "x");
		trabajo.agregarEmail(igual);
		cliente.recibir(e1);
		assertSame(e1, cliente.buscar("Hola"));
	}
}
