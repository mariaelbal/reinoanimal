package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa un animal dentro del reino animal.
 * Es la clase base de la que heredan el resto de animales.
 * Contiene atributos y métodos comunes a todos los animales.
 * @author María Elbal (autora del código original)
 * @author María Gutiérrez Gamero (refactorización y documentación)
 * @version 1.0 07/03/2026
 * Tarea de RA4 de la asignatura Entornos de Desarrollo
 *
 */

public class Animal {
    /** Nombre del animal */
    private String nombre;

    /**
     * Método de la acción de comer del animal.
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /**
     * Método de la acción de dormir del animal.
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }
    /**
     * Método de la acción de reproducirse del animal.
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }
    /**
     * Método de la acción de relacionarse con otro animal.
     * @param a Animal con el que se relaciona
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Constructor con parámetro nombre.
     * @param nombre Nombre del animal
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el nombre del animal como cadena de texto.
     * @return Nombre del animal
     */
    public String toString() {
        return this.getNombre();
    }

    /**
     * Obtiene el nombre del animal.
     * @return Nombre del animal
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del animal.
     * @param nombre nuevo nombre del animal
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
