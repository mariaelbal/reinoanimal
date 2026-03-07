package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un gato del reino animal.
 * Hereda de la clase Mamifero y la extiende con las características del gato
 * @author María Elbal (autora del código original)
 * @author María Gutiérrez Gamero (refactorización y documentación)
 * @version 1.0 07/03/2026
 * Tarea de RA4 de la asignatura Entornos de Desarrollo
 *
 */
public class Gato extends Mamifero {

    /**
     * Atributo que almacena el número de pelos del gato
     */
    private int pelos;

    /**
     * Constructor de la clase gato
     * @param nombre Nombre del gato
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /**
     * Método que especifica cómo es la acción de dormir en el gato
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Método que especifica el maullido del gato y su función
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Método que especifica la acción de relacionarse con el gato.
     * @param p animal con el que se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.toString());
    }

    /**
     * Método que devuelve el número de pelos del gato
     * @return Número de pelos del gato
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Método que establece el número de pelos del gato
     * @param pelos Número de pelos del gato
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }
}