package tester;

import static org.junit.jupiter.api.Assertions.*;

import servicio.Descuentos;

public class Test {

	    public void clienteVip() {
	        Descuentos service = new Descuentos();
	        double descuento = service.calculadoraDescuentos(100, true);
	        assertEquals(20, descuento);
	        System.out.println(descuento);
	    }

	    public void clienteNormal() {
	    	Descuentos service = new Descuentos();
	        double descuento = service.calculadoraDescuentos(100, false);
	        assertEquals(10, descuento);
	        System.out.println(descuento);
	    }

	    public void noHayDescuento() {
	    	Descuentos service = new Descuentos();
	        double descuento = service.calculadoraDescuentos(50, false);
	        assertEquals(0, descuento);
	        System.out.println(descuento);
	   }
}


/**
 * @author Sebastian Morales Jimenez
 * @date Feb 8, 2026
 * @version 1.0
 * @description Breve descripción de la clase
 */
