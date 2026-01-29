package app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ViajeroTest {

	@Test
	public void testConstructorVacio() {
	    
	    Viajero v = new Viajero();
	 
	    assertNotNull(v, "El objeto Viajero no debería ser nulo tras llamar al constructor");

	    assertNull(v.getNombre());
	}

	@Test
	void testConstructorParametros() {
			
		Viajero v = new Viajero ("Glenn", "Chavez", "DNI", "España");
		
			assertEquals("Glenn", v.getNombre());
			assertEquals("Chavez", v.getApellido());
			assertEquals("DNI", v.getDNI());
			assertEquals("España", v.getNacionalidad());
		}
	
	@Test
	void testSetters(){
		Viajero v = new Viajero();
		
		v.setNombre("Glenn");
		v.setApellido("Chavez");
		v.setDNI("DNI");
		v.setNacionalidad("España");
		
		assertEquals("Glenn", v.getNombre());
		assertEquals("Chavez", v.getApellido());
		assertEquals("DNI", v.getDNI());
		assertEquals("España", v.getNacionalidad());
		
	}
	
	@Test
	void testGetters(){
		Viajero v = new Viajero("Glenn", "Chavez", "DNI", "España");
		
		String nombre = v.getNombre();
		String apellido = v.getApellido();
		String dni = v.getDNI();
		String nacionalidad = v.getNacionalidad();
		
		assertEquals("Glenn", nombre);
		assertEquals("Chavez", apellido);
		assertEquals("DNI", dni);
		assertEquals("España", nacionalidad);
		
	}
	
	@Test
	void testToString() {
		Viajero p = new Viajero("Glenn", "Chavez", "DNI", "España");
		
		assertEquals("Glenn Chavez (DNI) | Nacionalidad=España", p.toString());
	}
}
