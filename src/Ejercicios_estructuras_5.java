
// Libreria para pedir datos desde consola
import java.util.Scanner;
// libreria para usar y ver arreglos
import java.util.Arrays;
// Libreria para usar en ArrayLists o Listas
import java.util.ArrayList;
// Liberia para usar sets 
import java.util.HashSet;
// Liberia para usar Map 
import java.util.HashMap;

public class Ejercicios_estructuras_5 {
    public static void main(String[] args) {

        Scanner dato = new Scanner(System.in);
        // 1. Crea un Array con 5 valores e imprime su longitud.
        /*
         * String[] paises = new String[5];
         * 
         * for (int i = 0; i < paises.length; i++) {
         * 
         * System.out.print("Ingrese el (" + (i + 1) + ") país: ");
         * String valor = dato.nextLine();
         * paises[i] = valor;
         * }
         * 
         * System.out.println(Arrays.toString(paises) + "\nEl largo del arreglo es de: "
         * + paises.length);
         */

        // 2. Modifica uno de los valores del Array e imprime el valor del índice antes
        // y después de modificarlo.
        /*
         * System.out.println("El valor a modificar es: (" + paises[3] + ")");
         * System.out.print("Ingrese el nuevo valor: ");
         * paises[3] = dato.nextLine();
         * System.out.println("El nuevo valor es: " + paises[3]);
         * System.out.println(Arrays.toString(paises));
         */

        // 3. Crea un ArrayList vacío.
        /* var numeros = new ArrayList<Integer>(); */

        // 4. Añade 4 valores al ArrayList y elimina uno a continuación.

        /*
         * int opcion = 1;
         * while (opcion == 1) {
         * System.out.print("Ingresa un numero entero: ");
         * numeros.add(dato.nextInt());
         * 
         * System.out.
         * print("Si quieres continuar elige 1 pero si quieres para pon otro numero: ");
         * opcion = dato.nextInt();
         * }
         * System.out.println(numeros);
         * System.out.println("El dato eliminado es: " + numeros.remove(1));
         * System.out.println(numeros);
         */

        // 5. Crea un HashSet con 2 valores diferentes.
        /*
         * var nombres = new HashSet<String>();
         * 
         * System.out.print("Ingresa el largo que tendra el HashSet: ");
         * int largo = dato.nextInt();
         * 
         * for (int i = 0; i < largo; i++) {
         * 
         * dato.nextLine();
         * System.out.print("Ingresa el (" + (i + 1) + ") dato de (" + largo +
         * ") que tendra el HashSet: ");
         * nombres.add(dato.nextLine());
         * }
         * System.out.println(nombres);
         */

        // 6. Añade un nuevo valor repetido y otro sin repetir al HashSet.
        /*
         * System.out.print("Ingresa un nuevo valor: ");
         * nombres.add(dato.nextLine());
         * System.out.print("Ingresa un valor repetido: ");
         * nombres.add(dato.nextLine());
         * 
         * System.out.println(nombres);
         */

        // 7. Elimina uno de los elementos del HashSet.
        /*
         * nombres.remove("Javier");
         * System.out.println(nombres);
         */

        // 8. Crea un HashMap donde la clave sea un nombre y el valor el número de
        // teléfono. Añade tres contactos.
        /*
         * var contactos = new HashMap<String, Integer>();
         * 
         * System.out.print("Ingresa el numero de datos que tendra el HashMap: ");
         * int largo = dato.nextInt();
         * String nom;
         * int num;
         * 
         * for (int i = 0; i < largo; i++) {
         * 
         * dato.nextLine();
         * System.out.print("Ingresa el nombre del (" + (i + 1) + ") contacto: ");
         * nom = dato.nextLine();
         * System.out.print("Ingresa el numero del (" + (i + 1) + ") contacto: ");
         * num = dato.nextInt();
         * 
         * contactos.putIfAbsent(nom, num);
         * }
         * 
         * System.out.println(contactos);
         */

        // 9. Modifica uno de los contactos y elimina otro.
        /*
         * dato.nextLine();
         * System.out.print("Ingresa el nombre a modificar: ");
         * nom = dato.nextLine();
         * 
         * if (contactos.containsKey(nom)) {
         * 
         * System.out.print("Ingresa el nuevo nombre: ");
         * String nomCambio = dato.nextLine();
         * System.out.print("Ingresa el nuevo telefono: ");
         * int numCambio = dato.nextInt();
         * contactos.remove(nom);
         * contactos.put(nomCambio, numCambio);
         * }
         * System.out.println(contactos);
         */

        // 10. Dado un Array, transfórmalo en un ArrayList, a continuación en un HashSet
        // y finalmente en un HashMap con clave y valor iguales.

        String[] nombresArreglo = { "Mario", "Carol", "David", "Diana", "Thomas", "Liliana", "Diana", "Julio",
                "Carol" };
        System.out.println("Arreglo: \n" + Arrays.toString(nombresArreglo));

        var nombresLista = new ArrayList<String>(Arrays.asList(nombresArreglo));
        System.out.println("Lista: \n" + nombresLista);

        var nombresHashSet = new HashSet<String>(nombresLista);
        System.out.println("HashSet: \n" + nombresHashSet);

        var nombresMaps = new HashMap<Integer, String>();
        int id = 1;
        for (String nombre : nombresHashSet) {

            nombresMaps.putIfAbsent(id, nombre);
            id++;
        }
        System.out.println("Map: \n" + nombresMaps);

        dato.close();
    }

}
