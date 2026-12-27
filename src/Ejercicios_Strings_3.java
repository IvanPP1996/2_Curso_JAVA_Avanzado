import java.util.Scanner;

public class Ejercicios_Strings_3 {

    public static void main(String[] args) {

        Scanner info = new Scanner(System.in);

        // 1. Concatena dos cadenas de texto.
        /*
         * System.out.print("Ingrese la primer palabra: ");
         * String pala_1 = info.nextLine();
         * System.out.print("Ingrese la segunda palabra: ");
         * String pala_2 = info.nextLine();
         * 
         * System.out.println(pala_1 + " " + pala_2);
         */

        // 2. Muestra la longitud de una cadena de texto.

        /*
         * System.out.print("Ingrese una frase o palabra: ");
         * String frase = info.nextLine();
         * 
         * System.out.println(frase.length());
         */

        // 3. Muestra el primer y último carácter de un string.
        /*
         * System.out.print("Ingrese una frase o palabra: ");
         * String frase = info.nextLine();
         * 
         * System.out.println(frase.charAt(0));
         * System.out.println(frase.charAt(frase.length() - 1));
         */

        // 4. Convierte a mayúsculas y minúsculas un string.
        /*
         * System.out.print("Ingresa una frase: ");
         * String frase = info.nextLine();
         * 
         * System.out.println(frase.toUpperCase());
         * System.out.println(frase.toLowerCase());
         */

        // 5. Comprueba si una cadena de texto contiene una palabra concreta.
        /*
         * System.out.print("Ingrese una frase especifica de lo que quiera: ");
         * String palabra = info.nextLine();
         * 
         * System.out.println(palabra.contains("rase"));
         */

        // 6. Formatea un string con un entero.
        /*
         * System.out.print("Ingresa tu primer nombre: ");
         * String nombre = info.nextLine();
         * System.out.print("Ingresa tu eda: ");
         * int edad = info.nextInt();
         * System.out.print("Ingresa tu numero de celular: ");
         * long tel = info.nextLong();
         * 
         * System.out.println(
         * String.format("EL compañero %s tiene %d años y su numero de celular es %d",
         * nombre, edad, tel));
         */

        // 7. Elimina los espacios en blanco al principio y final de un string.
        /*
         * String frase = "                      El dia a día de los casos       ";
         * System.out.println(frase.trim());
         * String frase =
         * "                El dia                a dia                todos somos iguales                "
         * ;
         * System.out.println(frase.replaceAll("                ", " "));
         */

        // 8. Sustituye todos los espacios en blanco de un string por un guión (-).
        /*
         * String frase = " El dia a día de los casos ";
         * System.out.println(frase.replace(" ", "-"));
         */

        // 9. Comprueba si dos strings son iguales.
        /*
         * String dato_1 = "La vida de los programadores de Java es muy diferente";
         * String dato_2 = "La vida de los programadores de Python es muy diferente";
         * String dato_3 = "La vida de los programadores de Java es muy diferente";
         * System.out.println(dato_1.equals(dato_2));
         * System.out.println(dato_1.equals(dato_3));
         */

        // 10. Comprueba si dos strings tienen la misma longitud.
        /*
         * System.out.print("Ingresa la primera frase: ");
         * String frase1 = info.nextLine();
         * System.out.print("Ingresa la segunda frase: ");
         * String frase2 = info.nextLine();
         * 
         * System.out.println(frase1.length() == frase2.length());
         */

        info.close();

    }
}
