package app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PilotoTest {

public void testConstructorVacio() {
	    
	    Piloto p = new Piloto();
	 
	    assertNotNull(p, "El objeto Piloto no debería ser nulo tras llamar al constructor");

	    assertNull(p.getNombre());
	}

	@Test
	void testConstructorParametros() {
			
		Piloto p = new Piloto ("Glenn", "Chavez", "DNI", "Codigo", 10);
		
			assertEquals("Glenn", p.getNombre());
			assertEquals("Chavez", p.getApellido());
			assertEquals("DNI", p.getDNI());
			assertEquals("Codigo", p.getCodigoPiloto());
			assertEquals(10, p.getHorasDeVuelo());
		}
	
	
	@Test
	void testSetters(){
		Piloto p = new Piloto();
		
		p.setNombre("David");
		p.setApellido("Bustamante");
		p.setDNI("DNI");
		p.setCodigoPiloto("Codigo");
		p.setHorasDeVuelo(10);
		
		assertEquals("David", p.getNombre());
		assertEquals("Bustamante", p.getApellido());
		assertEquals("DNI", p.getDNI());
		assertEquals("Codigo", p.getCodigoPiloto());
		assertEquals(10, p.getHorasDeVuelo());
	}
	
	@Test
	void testGetters(){
		Piloto p = new Piloto("David", "Bustamante", "DNI", "Codigo", 10);
		
		String nombre =p.getNombre();
		String apellido = p.getApellido();
		String dni = p.getDNI();
		String codigo = p.getCodigoPiloto();
		int horas = p.getHorasDeVuelo();
		
		assertEquals("David", nombre);
		assertEquals("Bustamante", apellido);
		assertEquals("DNI", dni);
		assertEquals("Codigo", codigo);
		assertEquals(10, horas);
	}
	
	@Test
	void testToString() {
		Piloto p = new Piloto("David", "Bustamante", "DNI", "Codigo", 10);
		
		assertEquals("David Bustamante (DNI) | CodigoPiloto=Codigo | Horas=10", p.toString());
	}
	
}
