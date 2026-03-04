package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa un animal genérico del reino animal.
 */
public class Animal {

    /** Nombre identificativo del animal. */
    private String nombre;

    /**
     * Constructor que inicializa el animal con un nombre.
     * @param nombre El nombre del animal.
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /** @return El nombre del animal. */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre El nuevo nombre del animal. */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el nombre del animal para su representación en texto.
     * @return El nombre del animal.
     */
    @Override
    public String toString() {
        return this.nombre;
    }

    /** Describe la acción de comer. */
    public void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /** Describe la acción de dormir. */
    public void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /** Describe el proceso de reproducción. */
    public void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Muestra la relación con otro animal.
     * @param a El animal con el que se relaciona.
     */
    public void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }
}