package estructuas;

// Opciones de uso de los arreglos
import java.util.Arrays;

public class Arreglos {
    public static void main(String[] args) {

        // Arreglos

        // Creando un arrreglo con su largo definido
        int[] numeros = new int[3];
        System.out.println(numeros.length);

        // Creando arreglo de Strings con datos y mostrar cada uno de esos datos por
        // indice
        String[] nombres = { "Mario", "Carol", "David", "Diana", "Liliana" };
        System.out.println(Arrays.toString(nombres));
        System.out.println(nombres[0]);
        System.out.println(nombres[3]);
        System.out.println(nombres[4]);

        // Modificar datos
        numeros[0] = 45;
        numeros[1] = 10;
        numeros[2] = 209;
        System.out.println(numeros[0]);
        System.out.println(numeros[1]);
        System.out.println(numeros[2]);

        nombres[4] = "Carlos";
        nombres[2] = null;
        System.out.println(nombres[4]);
        System.out.println(nombres[2]);
        System.out.println(Arrays.toString(nombres));
    }
}