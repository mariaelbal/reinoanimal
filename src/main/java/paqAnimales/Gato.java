package paqAnimales;

/**
 * Clase que representa un gato.
 *
 * Esta clase hereda de Mamifero
 */
public class Gato extends Mamifero {

    /**
     * Número de pelos del gato.
     */
    private int pelos;

    /**
     * Describe el comportamiento de sueño de un gato.
     * Sobrescribe el método dormir de la clase Animal.
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Simula el maullido de un gato
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Permite relacionar el gato con otro animal.
     *
     * @param p animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

    /**
     * Devuelve el número de pelos del gato
     * @return número de pelos
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Establece el número de pelos del gato.
     *
     * @param pelos número de pelos que tendrá el gato
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    /**
     * Constructor de la clase Gato.
     *
     * @param nombre nombre del gato
     */
    public Gato(String nombre) {
        super(nombre);
    }
}
