package actividad1y2;

import java.util.Timer;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;


/**
 * Programa de prueba con solo dos personas y retardos de magnitud entera.
 */

public class MainPractica3_2 {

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
		
		ScheduledThreadPoolExecutor ejecutorPlanificado = new ScheduledThreadPoolExecutor(9);
		
		Timer temporizadorRefresca = new Timer(true);
		temporizadorRefresca.scheduleAtFixedRate(new ActividadTimeadaRefresca(a), 0, 200);
	
		
		ejecutorPlanificado.scheduleAtFixedRate(a, 0, 2000, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p1, 0, 100, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p2, 0, 100, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p3, 0, 100, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p4, 0, 100, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p5, 0, 100, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p6, 0, 100, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p7, 0, 100, TimeUnit.MILLISECONDS);
		ejecutorPlanificado.scheduleAtFixedRate(p8, 0, 100, TimeUnit.MILLISECONDS);

	}	
}
