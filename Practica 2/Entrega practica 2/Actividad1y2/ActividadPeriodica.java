package Actividad1y2;

public class ActividadPeriodica extends Thread {
		
	private Ascensor ascensor; //Ascensor que se quiere refrescar
	private int periodo; //retraso entre refresco y refresco
	
	public ActividadPeriodica(Ascensor ascensor, int periodo) {
		this.ascensor = ascensor;
		this.periodo = periodo;
	}
	
	@Override
	public void run() {
		
		setPriority(MAX_PRIORITY);
		
		while (true) {
			ascensor.refresca();
			try {
				sleep(periodo);
			} catch (InterruptedException e) {
			}	
		}
			
	}
}

