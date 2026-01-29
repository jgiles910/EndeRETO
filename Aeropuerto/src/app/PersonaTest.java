package app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PersonaTest {
	
	@Test
	public void testConstructorVacio() {
	    
	    Persona p = new Persona();
	    
	    assertNotNull(p, "El objeto Persona no debería ser nulo tras llamar al constructor");

	    assertNull(p.getNombre());
	}

	@Test
	void testConstructorParametros() {
			
		Persona p = new Persona ("Jonathan", "Giles", "DNI");
		
			assertEquals("Jonathan", p.getNombre());
			assertEquals("Giles", p.getApellido());
			assertEquals("DNI", p.getDNI());
		}
	
	@Test
	void testSetters(){
		Persona p = new Persona();
		
		p.setNombre("Jonathan");
		p.setApellido("Giles");
		p.setDNI("DNI");
		
		assertEquals("Jonathan", p.getNombre());
		assertEquals("Giles", p.getApellido());
		assertEquals("DNI", p.getDNI());
	}
	
	void testGetters(){
		Persona p = new Persona("Jonathan", "Giles", "DNI" );
		
		String nombre = p.getNombre();
		String apellido = p.getApellido();
		String dni = p.getDNI();
		
		assertEquals("Jonathan", nombre);
		assertEquals("Giles", apellido);
		assertEquals("DNI", dni);
		
	}
	
	void testToString() {
		Persona p = new Persona("Jonathan", "Giles", "DNI" );
		
		assertEquals("Jonathan Giles (DNI)", p.toString());
	}
	
	
}
