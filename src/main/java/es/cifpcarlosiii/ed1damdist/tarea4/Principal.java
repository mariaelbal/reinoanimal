package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase principal del programa.
 * Contiene el método main
 * @author María Elbal (autora del código original)
 * @author María Gutiérrez Gamero (refactorización y documentación)
 * @version 1.0 07/03/2026
 * Tarea de RA4 de la asignatura Entornos de Desarrollo
 *
 */
public class Principal {

    /**
     * Método principal del programa.
     * Crea objetos de las clases Animal, Mamifero, Perro y Gato
     * y muestra su comportamiento.
     * @param args argumentos que puede recibir el programa al ejecutarse
     */


    public static void main(String[] args) {

/*
Esquema de clases de reino-animal        
                  Animal
                    |
                    |
                Mamifero
                /       \
               /         \        
          Perro          Gato
*/


        Animal animal = new Animal("Leon");

        Mamifero mamifero = new Mamifero("Tigre");

        Perro toby = new Perro("Toby");

        Gato isidoro = new Gato("Isidoro");
        isidoro.setPelos(4);

        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        Animal array[] = new Animal[4];

        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        for (int i = 0; i < array.length; i++) {
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }

    }
}