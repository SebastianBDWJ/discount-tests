package main;

import servicio.Descuentos;
import tester.Test;

public class Main {

	public static void main(String[] args) {
		
		Descuentos descuentos = new Descuentos();
		
		System.out.println("Cliente VIP, compra 50:");
        System.out.println("Descuento: " +
        	descuentos.calculadoraDescuentos(50, false));

        System.out.println("\nCliente VIP, compra 100:");
        System.out.println("Descuento: " +
        	descuentos.calculadoraDescuentos(100, true));
		
//		Test test = new Test();
//		test.clienteVip();
//		test.clienteNormal();
//		test.noHayDescuento();

	}

}

/**
 * @author Sebastian Morales Jimenez
 * @date Feb 8, 2026
 * @version 1.0
 * @description Breve descripción de la clase
 */
