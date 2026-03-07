package paqAnimales;

/**
 * Clase que representa un perro dentro del reino animal.
 *
 * Esta clase hereda de Mamifero.
 */
public class Perro extends Mamifero {

    /**
     * Describe el comportamiento de sueño del perro.
     * Sobrescribe el método dormir definido en la clase Animal.
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Simula el ladrido de un perro
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Simula el gruñido de un perro.
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Permite relacionar el perro con otro animal.
     *
     * @param p animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }

    /**
     * Constructor de la clase Perro
     *
     * @param nombre nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }
}
