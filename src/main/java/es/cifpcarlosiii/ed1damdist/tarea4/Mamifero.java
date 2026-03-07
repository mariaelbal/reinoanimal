package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un mamífero dentro del reino animal.
 * Hereda de la clase Animal y modifica algunos comportamientos
 * @author María Elbal (autora del código original)
 * @author María Gutiérrez Gamero (refactorización y documentación)
 * @version 1.0 07/03/2026
 * Tarea de RA4 de la asignatura Entornos de Desarrollo
 *
 */

public class Mamifero extends Animal {

    /**
     * Constructor de la clase Mamifero.
     * @param nombre nombre del mamífero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Método que especifica la reproducción del mamífero como vivípara
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Método que especifica la acción de relacionarse
     * con otro mamífero.
     * @param m animal con el que se relaciona
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.toString());
    }

}