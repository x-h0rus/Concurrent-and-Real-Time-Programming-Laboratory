package actividad3;

import java.util.TimerTask;

public class ActividadTimeadaCancelar extends TimerTask{

	private Persona persona;
	
	public ActividadTimeadaCancelar(Persona p) {
		this.persona = p;
	}
	
	public void run() {
		persona.cancelar();
	}
}
