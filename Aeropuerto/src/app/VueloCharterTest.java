package app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VueloCharterTest {

	@Test
	void testAgregarPasajero() {
		
		
		fail("Not yet implemented");
	}

	@Test
	void testObtenerPrecioVuelo() {
		fail("Not yet implemented");
	}

	@Test
	void testToString() {
		fail("Not yet implemented");
	}

	@Test
	void testVueloCharterConstructorConParametros() {
		//Creo de primera los objetos necesarios para rellenar el objeto vuelo
		// un vuelo contiene viajeros 
		Viajero viajero = new Viajero("Jonathan", "Giles", "DNI", "Español" );
		// un vuelo contiene pilotos
		Piloto piloto = new Piloto("David", "Garcia", "Dni", "Codigo", 10);
		
		//tengo los atributos del objeto vuelo por lo que ahora creo el objeto vuelo
		VueloCharter vueloCharter = new VueloCharter("CodigoVuelo", piloto, 50 , 1000, 50 );
		
		//añado el viajero al vuelo
		vueloCharter.agregarPasajero(viajero);
		vueloCharter.setCodigoVuelo("Codigo");
		// y añado el piloto ademas de los demas atributos.
		vueloCharter.setPiloto(piloto);
		vueloCharter.setNumeroPasajeros(100);
		vueloCharter.setPrecioPorPasajero(1000);
		
		
		
		
	}

}
