package paqAnimales;

/**
 * Clase que representa un mamífero.
 * Hereda de la clase Animal y redefine algunos comportamientos.
 */
public class Mamifero extends Animal {

    /**
     * Describe el tipo de reproducción de los mamíferos.
     * Sobrescribe el método definido en la clase Animal
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Permite relacionar un mamífero con otro animal.
     *
     * @param m animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }

    /**
     * Constructor de la clase Mamífero
     *
     * @param nombre nombre del mamífero
     */
    public Mamifero(String nombre) {
        super(nombre);
    }
}
