package paqAnimales;

/**
 * Clase que representa un animal.
 * Define atributos y comportamientos comunes a todos los animales del sistema
 */

public class Animal {

    /**
     * Nombre del animal.
     */
    private String nombre;


    /**
     * Simula la acción de comer de un animal.
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /**
     * Simula la acción de dormir de un animal.
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Simula la acción de reproducirse de un animal.
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Permite que un animal se relacione con otro.
     * @param a animal con el que se relaciona.
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Devuelve el nombre del animal.
     *
     * @return nombre del animal
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece o modifica el nombre del animal.
     *
     * @param nombre nuevo nombre del animal
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve una representación en texto del animal.
     *
     * @return nombre del animal
     */
    @Override
    public String toString() {
        return nombre;
    }

    /**
     * Constructor del animal.
     *
     * @param nombre nombre del animal
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }
}
