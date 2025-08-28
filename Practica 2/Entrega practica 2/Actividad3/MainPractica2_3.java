package Actividad3;

import java.util.Timer;


/**
 * Programa de prueba con solo dos personas y retardos de magnitud entera.
 */

public class MainPractica2_3 {

	public static void main(String[] args) {
		
		Ascensor a = new Ascensor();
		ActividadTimeadaRefresca atr = new ActividadTimeadaRefresca(a);
		
		Timer temporizadorRefresca = new Timer();
		Timer temporizadorAscensor = new Timer();
		
		temporizadorAscensor.scheduleAtFixedRate(a, 0, 2000);
		temporizadorRefresca.scheduleAtFixedRate(atr, 0, 200);
		
		
		Persona p1 = new Persona(1, 4, 6000, ColorFig.azul, a);
		Persona p2 = new Persona(3, 0, 4000, ColorFig.verde, a);
		Persona p3 = new Persona(2, 1, 5500, ColorFig.rojo, a);	
		Persona p4 = new Persona(3, 4, 1500, ColorFig.naranja, a);
		Persona p5 = new Persona(1, 3, 700, ColorFig.gris, a);
		Persona p6 = new Persona(0, 1, 450, ColorFig.negro, a);
		Persona p7 = new Persona(1, 3, 350, ColorFig.magenta, a);
		Persona p8 = new Persona(0, 1, 200, ColorFig.rosa, a);
		
			
		p1.start();
		p2.start();
		p3.start();
		p4.start();
		p5.start();
		p6.start();
		p7.start();
		p8.start();
	}	
	
	
}
