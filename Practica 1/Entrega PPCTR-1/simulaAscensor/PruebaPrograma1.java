package simulaAscensor;

/**
 * Programa de prueba con solo dos personas y retardos de magnitud entera.
 */

import fundamentos.*;

public class PruebaPrograma1 {

	
	public static void main(String[] args) {
		
		Ascensor a = new Ascensor();
		
		Persona p1 = new Persona(1, 4, 6000, ColorFig.azul, a);//necesaria
		Persona p2 = new Persona(3, 0, 4000, ColorFig.verde, a);//necesaria
		Persona p3 = new Persona(3, 4, 8000, ColorFig.rojo, a); //creada por mi
		
		while (true) {
			a.mueve();
			
			p1.camina();
			p2.camina();
			p3.camina();
			
		}		
	}	
}
