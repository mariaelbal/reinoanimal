package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Representa la clase base y proporciona la estructura común para todos los animales
 */
public class Animal {
    /** Nombre identificativo de cada animal*/
    private String nombre;

    /**
     * Constructor encargado de iniciar cada animal con un nombre.
     * @param nombre Nombre asignado al animal.
     */
    public Animal(String nombre) {
    }

    /** Constructor sin parámetros */
    public Animal() {

    }

    void comer() {
        System.out.println("Necesita comer diariamente para sobrevivir");
    }

    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Debuelve una interpretación en texto del animal
     * @return Nombre del animal
     */
    @Override
    public String toString() {
        return nombre;
    }

    /**
     * Establece o modifica el nombre del animal
     * @return nombre Nuevo nombre a asignar
     */
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
