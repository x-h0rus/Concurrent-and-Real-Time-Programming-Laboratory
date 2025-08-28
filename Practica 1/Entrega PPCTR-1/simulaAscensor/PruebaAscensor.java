package simulaAscensor;
/**
 * Prueba de la simulacion del ascensor sin control de las reglas de movimiento de las personas
 * 
 * @author (J. Javier Gutierrez) 
 * @version (27-9-2020)
 */

import fundamentos.*;

public class PruebaAscensor
{

    public static void main(String[] args) {

        Ascensor a=new Ascensor();
        Persona p1=new Persona(0,4,1000,ColorFig.verde,a);
        Persona p2=new Persona(0,4,1000,ColorFig.rojo,a);
        Persona p3=new Persona(0,4,1000,ColorFig.negro,a);
        Persona p4=new Persona(0,4,1000,ColorFig.rosa,a);

        a.insertaEnAscensor(p1);
        a.insertaEnAscensor(p2);
        a.insertaEnAscensor(p3);
        a.insertaEnAscensor(p4);

        a.mueve();

        a.borraDeAscensor(p2);
        a.borraDeAscensor(p3);
        a.insertaEnPasillo(p2,1);
        a.insertaEnPasillo(p3,1);

        a.mueve();
        
        a.borraDeAscensor(p1);
        a.borraDePasillo(p3,1);
        a.insertaEnEspera(p3,1);
        a.insertaEnEspera(p1,1);

        a.mueve();

        a.insertaEnEspera(p4,1);
        a.insertaEnEspera(p2,1);
        a.insertaEnEspera(p2,0);
        a.insertaEnEspera(p4,0);

        a.mueve();
        a.borraDeEspera(p1,1);
        a.borraDeEspera(p2,1);

        for (int i=1; i<=15; i++)
        {
            a.mueve();
        }
    }

}
