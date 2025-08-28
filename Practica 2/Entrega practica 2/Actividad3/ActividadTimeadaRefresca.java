package Actividad3;

import java.util.TimerTask;

public class ActividadTimeadaRefresca extends TimerTask{

	private Ascensor ascensor;
	
	public ActividadTimeadaRefresca(Ascensor a) {
		this.ascensor = a;
	}
	
	public void run() {
		ascensor.refresca();
		
	}
}
