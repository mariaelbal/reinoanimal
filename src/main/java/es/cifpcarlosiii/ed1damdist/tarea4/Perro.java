package es.cifpcarlosiii.ed1damdist.tarea4;

/** Representa a un perro y sus comportamientos */
public class Perro extends Mamifero {

    /**
     * Constructor para crear un perro con nombre propio
     * @param nombre Nombre del perro
     */
    public Perro(String nombre) {
        super(nombre);
    }

    public Perro() {
        super();
    }

    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }
    /** emite un ladrido mediante consola */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }
    /** emite un gruñido mediante consola */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.toString());
    }

}
