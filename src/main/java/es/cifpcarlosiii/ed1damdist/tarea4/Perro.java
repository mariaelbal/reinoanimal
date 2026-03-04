package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase que representa a un perro.
 */
public class Perro extends Mamifero {

    /**
     * Constructor para Perro.
     * @param nombre Nombre del perro.
     */
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /** Emite un ladrido. */
    public void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /** Emite un gruñido. */
    public void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    @Override
    public void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }
}