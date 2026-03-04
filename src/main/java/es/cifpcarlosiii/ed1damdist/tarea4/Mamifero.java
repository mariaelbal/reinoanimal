package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a los animales mamíferos.
 */
public class Mamifero extends Animal {

    /**
     * Constructor para Mamífero.
     * @param nombre Nombre del mamífero.
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    @Override
    public void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    @Override
    public void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}