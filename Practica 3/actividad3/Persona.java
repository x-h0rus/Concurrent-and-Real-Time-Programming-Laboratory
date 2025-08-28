package actividad3;


/**
 * Clase que almacena la informacion del movimiento de una persona en un edificio
 * El movimiento de una se persona se caracterizará por el paso del pasillo de una planta origen
 * a la zona de espera de esa planta, para tomar el ascensor.
 * Una vez en la planta de destino, sale del ascensor a la zona de espera, y de alli al pasillo.
 * En ese momento se permutan las plantas origen y destino y se vuelve a iniciar el movimiento.
 * En todos los cambios de posicion se deja pasar el retraso indicado.
 * 
 * @author (J. Javier Gutierrez) 
 * @version (27-9-2020)
 */



public class Persona implements Runnable
{
    // Atributos de la persona en movimiento por el edificio
    private int plantaOrigen;   // Planta de partida
    private int plantaDestino;  // Planta destino
    private int retraso;        // Tiempo que transcurre en el cambio de posicion
    private ColorFig color;     // Color que representa a la persona en el dibujo
    private Ascensor ascensor;  // Ascensor que se utiliza
    
    private int auxiliar;
    private boolean ejecutando = true;
    Thread hiloEjecutando;


    /**
     * Constructor al que se le suministran los valores de los atributos
     */
    public Persona(int plantaOrigen, int plantaDestino,int retraso,ColorFig color, Ascensor ascensor)
    {
        this.plantaOrigen=plantaOrigen;
        this.plantaDestino=plantaDestino;
        this.retraso=retraso;
        this.color=color;
        this.ascensor=ascensor;
        ascensor.insertaEnPasillo(this,plantaOrigen);
    }

    /**
     * Observador que devuelve la planta de origen
     * 
     * @return entero con el valor de la planta de origen
     */
    public int plantaOrigen ()
    {
        return plantaOrigen;
    }

    /**
     * Observador que devuelve la planta de destino
     * 
     * @return entero con el valor de la planta de destino
     */
    public int plantaDestino ()
    {
        return plantaDestino;
    }

    /**
     * Observador que devuelve el retraso en el cambio de posicion
     * 
     * @return entero con el valor del retraso
     */
    public int retraso ()
    {
        return retraso;
    }

    /**
     * Observador que devuelve el color que representa a la persona en el dibujo
     * 
     * @return ColorFig con el color de la personan
     */
    public ColorFig color ()
    {
        return color;
    }

    /**
     * Observador que devuelve el color que representa a la persona en el dibujo
     * 
     * @return ColorFig con el color de la personan
     */
    public Ascensor ascensor ()
    {
        return ascensor;
    }
    

    /**
     * Realiza el movimiento de la persona con la temporizacion adecuada entre cambios de posicion
     * y controlando la subida y bajada de la persona al ascensor en las plantas adecuadas y cuando 
     * el ascensor esta parado 
     */
    private void camina ()
    {
    	//esperamos el retraso del pasillo
    	try {
			Thread.sleep(retraso);
		} catch (InterruptedException e) {
			ascensor.borraDePasillo(this, plantaOrigen);
			return;
		}
    	
       	//Aqui ya hemos esperado el retraso del pasillo por lo que podemos avanzar
    	ascensor.borraDePasillo(this, plantaOrigen);
    	ascensor.insertaEnEspera(this, plantaOrigen);
    	//La persona ya esta en sala de espera
    	//Esperamos el retraso de la sala de espera
    	try {
			Thread.sleep(retraso);
		} catch (InterruptedException e) {
			ascensor.borraDeEspera(this, plantaOrigen);
			return;
		}
    	
    	//Aqui ya hemos esperado el retraso de la sala de espera
    	//Tenemos que esperar a que llegue el ascensor comprobandolo cada 100ms
    	while(!(ascensor.plantaActual() == this.plantaOrigen && ascensor.estaParado() == true)) {
    		try {
    			Thread.sleep(100);
    		} catch (InterruptedException e) {
    			ascensor.borraDeEspera(this, plantaOrigen);
    			return;
    		}
    	}
    	//Si pasa este bucle en teoria el ascensor ya esta en la planta actual y esta parado
    	ascensor.borraDeEspera(this, plantaOrigen);
    	ascensor.insertaEnAscensor(this);
    	//Ahora esta subido en el ascensor
    	//Comprobamos cada 100ms si esta en la planta destino
    	while(!(ascensor.plantaActual() == this.plantaDestino && ascensor.estaParado() == true)) {
    		try {
    			Thread.sleep(100);
    		} catch (InterruptedException e) {
    			ascensor.borraDeAscensor(this);
    			return;
    		}
    	}
    	//Si pasa este bucle en teoria el ascensor ya esta en la planta destino y esta parado.
    	ascensor.borraDeAscensor(this);
    	ascensor.insertaEnEspera(this, plantaDestino);
    	//Una vez que estamos en la sala de espera espermos el retraso
    	try {
			Thread.sleep(retraso);
		} catch (InterruptedException e) {
			ascensor.borraDeEspera(this, plantaDestino);
			return;
		}
    		
    	//Una vez esperado el retraso pasamos al pasillo
    	ascensor.borraDeEspera(this, plantaDestino);
    	ascensor.insertaEnPasillo(this, plantaDestino);
    	//Ahora tenemos que cambiar las plantas
    	auxiliar = plantaDestino;
    	plantaDestino = plantaOrigen;
    	plantaOrigen = auxiliar;
    }
      
    public void cancelar() {
    	hiloEjecutando.interrupt();
    	ejecutando = false;
    }
    
    public void run() {
    	hiloEjecutando = Thread.currentThread();
		while(ejecutando == true) {
			camina();
		} 
    }
    
    

}
