package simulaAscensor;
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

import fundamentos.*;

public class Persona
{
    // Atributos de la persona en movimiento por el edificio
    private int plantaOrigen;   // Planta de partida
    private int plantaDestino;  // Planta destino
    private int retraso;        // Tiempo que transcurre en el cambio de posicion
    private ColorFig color;     // Color que representa a la persona en el dibujo
    private Ascensor ascensor;  // Ascensor que se utiliza
    
    int sitioEdificio = 1; //Sitio en el que se encuentra dentro del edificio. 1.Pasillo
    					   //2.Espera 3.Ascensor
    int contador = 1;	   //numero de veces que el ascensor se para (2s)
    int movimientos = 0;   // numero de veces que la persona se mueve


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
     * Metodo que calcula los ciclos de ascensor que tienen que ejecutarse para que la 
     * persona se peuda mover.
     * @return int numero de ciclos ascensor
     */
    public int tiempoEsperaPersona() {
    	return  retraso/2000;
    }

    /**
     * Realiza el movimiento de la persona con la temporizacion adecuada entre cambios de posicion
     * y controlando la subida y bajada de la persona al ascensor en las plantas adecuadas y cuando 
     * el ascensor esta parado 
     */
    public void camina ()
    {
    	if (ascensor.estaParado() == true) {
			contador++;
		}
    	
    	/**Comprobamos que la persona esta en el pasillo, que ha pasado su tiempo de retardo y que no viene de la sala de espera
    	 * 
    	 */
    	if (sitioEdificio == 1 && contador == tiempoEsperaPersona()
    			&& movimientos < 3){
			ascensor.borraDePasillo (this,plantaOrigen);
			ascensor.insertaEnEspera(this,plantaOrigen);
			sitioEdificio = 2;
			contador = 0;
			movimientos++;
		}
		
    	/**
    	 * Comprobamos que la persona esta en la sala de espera, que ha pasado su tiempo de retardo y que viene del pasillo 
    	 */
		if (sitioEdificio == 2 && contador >= tiempoEsperaPersona()
				&& ascensor.plantaActual() == plantaOrigen && movimientos < 3){
			ascensor.borraDeEspera(this, plantaOrigen);
			ascensor.insertaEnAscensor(this);
			sitioEdificio = 3;
			contador = 0;
			movimientos++;
		}
		
		/**
		 * Comprobamos que la persona esta en el ascensor y que ha llegado a la planta deseada
		 */
		if (sitioEdificio == 3 && ascensor.plantaActual() == plantaDestino) {
			ascensor.borraDeAscensor(this);
			ascensor.insertaEnEspera(this, plantaDestino);
			sitioEdificio = 2;
			contador = 0;
			movimientos++;
		}
		
		/**
		 * Comprobamos que la persona esta en la sala de espera, que ha pasado su tiempo de retardo y que viene del ascensor
		 */
		if (sitioEdificio == 2 && contador >= tiempoEsperaPersona()
				 && movimientos > 2) {
			ascensor.borraDeEspera(this, plantaDestino);
			ascensor.insertaEnPasillo(this, plantaDestino);
			sitioEdificio = 1;
			contador = 0;
			movimientos = 0;
			
			int auxiliar = plantaDestino;
			plantaDestino = plantaOrigen;
			plantaOrigen = auxiliar;
		}
		
		
		
    }

}
