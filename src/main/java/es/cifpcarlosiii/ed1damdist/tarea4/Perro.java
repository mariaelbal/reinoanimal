package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un perro del reino animal.
 * Hereda de la clase Mamifero y la extiende con las características del perro
 * @author María Elbal (autora del código original)
 * @author María Gutiérrez Gamero (refactorización y documentación)
 * @version 1.0 07/03/2026
 * Tarea de RA4 de la asignatura Entornos de Desarrollo
 *
 */
public class Perro extends Mamifero {

    /**
     * Constructor de la clase perro
     * @param nombre Nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Método que especifica cómo es la accion de dormir en el perro
     */
        @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Método que especifica el ladrido del perro y su función
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Método que especifica el gruñir del perro y sonido
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Método que especifica la acción de relacionarse con el perro.
     * @param p animal con el que se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.toString());
    }
}
