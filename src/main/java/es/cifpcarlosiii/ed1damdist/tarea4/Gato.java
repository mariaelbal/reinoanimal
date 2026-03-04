package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un gato.
 */
public class Gato extends Mamifero {

    /** Cantidad de pelos del gato. */
    private int pelos;

    /**
     * Constructor para Gato.
     * @param nombre Nombre del gato.
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /** @return La cantidad de pelos. */
    public int getPelos() {
        return pelos;
    }

    /** @param pelos Nueva cantidad de pelos. */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    @Override
    public void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /** Emite un maullido. */
    public void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    @Override
    public void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }
}