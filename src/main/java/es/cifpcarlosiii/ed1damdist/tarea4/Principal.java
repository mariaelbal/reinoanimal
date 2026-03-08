package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase principal que contiene el punto de entrada
 * Se encarga de instanciar objetos y demostrar el polimorfismo
 */
public class Principal {

    /**
     * Método principal que ejecuta la tarea
     * @param args argumentos en la linea de comandos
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

        /** Nombres cambiados a mano según mi preferencia*/
        Animal animal = new Animal("iguana");

        Mamifero mamifero = new Mamifero("lobo");

        Perro toby = new Perro("cayde");

        Gato isidoro = new Gato("randy");
        isidoro.pelos = 4;

        animal = isidoro;

        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.pelos);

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
