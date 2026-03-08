package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase de los animales mamíferos
 * Hereda la clase animal
 */
public class Mamifero extends Animal {

    /**
     * Crea un mamífero con un nombre específico
     * @param nombre Nombre del mamífero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /** Constructor por defecto */
    public Mamifero() {

    }

    /** Indica el tipo de reproducción */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.toString());
    }
}
