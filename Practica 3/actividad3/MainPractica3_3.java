package actividad3;

import java.util.Timer; 
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;


/**
 * Programa de prueba con solo dos personas y retardos de magnitud entera.
 */

public class MainPractica3_3 {

	public static void main(String[] args) {

		Ascensor a = new Ascensor();
		
		Persona p1 = new Persona(1, 4, 6000, ColorFig.azul, a);
		Persona p2 = new Persona(3, 0, 4000, ColorFig.verde, a);
		Persona p3 = new Persona(2, 1, 5500, ColorFig.rojo, a);	
		Persona p4 = new Persona(3, 4, 1500, ColorFig.naranja, a);
		Persona p5 = new Persona(1, 3, 700, ColorFig.gris, a);
		Persona p6 = new Persona(0, 1, 450, ColorFig.negro, a);
		Persona p7 = new Persona(1, 3, 350, ColorFig.magenta, a);
		Persona p8 = new Persona(0, 1, 200, ColorFig.rosa, a);
		
		ThreadPoolExecutor ejecutor = new ThreadPoolExecutor(9, 9, 0, TimeUnit.MILLISECONDS,
				new ArrayBlockingQueue<Runnable>(1));
		
		Timer temporizadorRefresca = new Timer(true);
		temporizadorRefresca.scheduleAtFixedRate(new ActividadTimeadaRefresca(a), 0, 200);
	
		Timer temporizadorPersona1 = new Timer();
		temporizadorPersona1.schedule(new ActividadTimeadaCancelar(p5), 25000);
		Timer temporizadorPersona2 = new Timer();
		temporizadorPersona2.schedule(new ActividadTimeadaCancelar(p6), 25000);
		Timer temporizadorPersona3 = new Timer();
		temporizadorPersona3.schedule(new ActividadTimeadaCancelar(p7), 25000);
		Timer temporizadorPersona4 = new Timer();
		temporizadorPersona4.schedule(new ActividadTimeadaCancelar(p8), 25000);
		
		ejecutor.execute(a);
		ejecutor.execute(p1);
		ejecutor.execute(p2);
		ejecutor.execute(p3);
		ejecutor.execute(p4);
		ejecutor.execute(p5);
		ejecutor.execute(p6);
		ejecutor.execute(p7);
		ejecutor.execute(p8);
		
	}	
}
