package app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VueloTest {

	@Test
	
	//Compruebo que los getters y setters funcionen
	//Hago uso de ambos en este test
	//Para crear el objeto Vuelo primero tengo que crear un objeto Piloto
	void testSettersGetters(){
		Piloto p = new Piloto("David", "Garcia", "Dni", "Codigo", 10);
		Vuelo v = new Vuelo();
		
		v.setCodigoVuelo("Codigo");
		v.setPiloto(p);
		v.setNumeroPasajeros(100);
		v.setPrecioPorPasajero(1000);
		
	
		
		assertEquals("Codigo", v.getCodigoVuelo());
		assertEquals(p, v.getPiloto());
		assertEquals(100, v.getNumeroPasajeros());
		assertEquals(1000, v.getPrecioPorPasajero());
		
	}
	
	// compruebo que el objeto NO es Null
	//Pero tambien compruebo que los atributos que he usado si sean NULL, ya que
	// he creado el objeto con un constructor vacio
	@Test
	void testConstructor(){
		
		Vuelo v = new Vuelo();
		assertNotNull(v);
		assertNull(v.getCodigoVuelo());
		
	}
	
	@Test
	void testToString() {
		Viajero viaj = new Viajero("Jonathan", "Giles", "DNI", "Español" );
		
		
		Piloto pil = new Piloto("David", "Garcia", "Dni", "Codigo", 10);
		Vuelo vuel = new Vuelo();
		
		vuel.agregarPasajero(viaj);
		
		vuel.setCodigoVuelo("Codigo");
		vuel.setPiloto(pil);
		vuel.setNumeroPasajeros(100);
		vuel.setPrecioPorPasajero(1000);
	
		
		
		String texto = vuel.toString();
		
		assertTrue(texto.contains("David"));
		
	}
	
  /* Viajero pasajero = new Viajero("Jonathan", "Giles", "DNI", "Español" );
	
	Piloto pil = new Piloto("David", "Garcia", "Dni", "Codigo", 10);
	Vuelo vuel = new Vuelo("Codigo", pil, 100, 1000);
	vuel.agregarPasajero(pasajero);
	
	String texto = vuel.toString();
	assertTrue(texto.contains("David"));*/
}
