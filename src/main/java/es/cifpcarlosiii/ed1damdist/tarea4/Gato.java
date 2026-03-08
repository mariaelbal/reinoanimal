package es.cifpcarlosiii.ed1damdist.tarea4;

/** Representa a un gato junto a la información sobre su pelo y comportamiento*/
public class Gato extends Mamifero {
    /** Cantidad o tipo de pelo */
    private int pelos;

    /**
     * Constructor para crear un gato con nombre
     * @param nombre Nombre del gato
     */
    public Gato(String nombre) {
        super(nombre);
    }

    public Gato() {

    }

    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }
    /** emite un maullido por consola */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.toString());
    }

    /**
     * Obtiene el valor del atributo pelos
     * @return Cantidad de pelos
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Establece el valor del atributo pelos
     * @param pelos Valor numerico de pelos
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }
}