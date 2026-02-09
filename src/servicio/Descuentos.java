package servicio;

public class Descuentos {

	public double calculadoraDescuentos(int precio, boolean persona) {
		if (persona) {
            return precio * 0.20;
        }

        if (precio >= 100) {
            return precio * 0.10;
        }
		return 0;
	}
}

/**
 * @author Sebastian Morales Jimenez
 * @date Feb 8, 2026
 * @version 1.0
 * @description Breve descripción de la clase
 */
