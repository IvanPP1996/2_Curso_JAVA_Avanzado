import java.util.Scanner;

public class Ejercicios_Variables_1 {
    public static void main(String[] args) throws Exception {

        Scanner dato = new Scanner(System.in);

        // 1. Declara una variable de tipo String y asígnale tu nombre.

        /*
         * System.out.print("Ingresa el nombre que quieres asignar a la variable: ");
         * String nombre = dato.nextLine();
         * System.out.println("Tu nombre es: " + nombre);
         */

        // 2. Crea una variable de tipo int y asígnale tu edad.

        /*
         * System.out.print("Ingresa tu edad: ");
         * int edad = dato.nextInt();
         * System.out.println("Tu edad es: " + edad + " años.");
         */

        // 3. Crea una variable double con tu altura en metros.

        /*
         * System.out.print("Ingresa la altura de la casa: ");
         * double altura = dato.nextDouble();
         * System.out.println("La altura es: " + altura);
         */

        // 4. Declara una variable de tipo boolean que indique si te gusta programar.

        /*
         * boolean pregunta = true;
         * System.out.println("Te gusta programar " + pregunta);
         */

        // 5. Declara una constante con tu email.

        /*
         * System.out.print("Igresa tu correo: ");
         * final String correo = dato.nextLine();
         * System.out.println("Tu correo es: " + correo);
         */

        // 6. Crea una variable de tipo char y guárdale tu inicial.

        /*
         * System.out.print("Ingresa la inicial de tu primer nombre: ");
         * char inicial = dato.next().charAt(0);
         * System.out.println("Tu inical es: " + inicial);
         */

        // 7. Declara una variable de tipo String con tu localidad, y a continuación
        // cambia su valor y vuelve a imprimirla.

        /*
         * System.out.print("Ingresa tu localidad: ");
         * String localidad = dato.nextLine();
         * System.out.println("Tu localidad es: " + localidad);
         * System.out.print("Ingresa tu nueva localidad: ");
         * localidad = dato.nextLine();
         * System.out.println("Tu localidad ahora es: " + localidad);
         */

        // 8. Crea una variable int llamada a, otra b, e imprime la suma de ambas.

        /*
         * System.out.print("Ingresa el primer número: ");
         * int num1 = dato.nextInt();
         * System.out.print("Ingresa el segundo número: ");
         * int num2 = dato.nextInt();
         * 
         * System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
         */
        // 9. Imprime el tipo de dos variables creadas anteriormente.

        /*
         * String comando = "Hola";
         * boolean valor = false;
         * 
         * System.out.println("El tipo de dato de " + comando + " es: " + ((Object)
         * comando).getClass().getSimpleName());
         * System.out.println("El tipo de dato de " + valor + " es: " + ((Object)
         * valor).getClass().getSimpleName());
         */

        // 10. Intenta declarar una variable sin inicializarla y luego asígnale un valor
        // antes de imprimirla.

        /*
         * int confirmar;
         * System.out.print("Ingresa la cantidad de productos que hay en bodega: ");
         * confirmar = dato.nextInt();
         * System.out.println("La cantidad de productos que hay es: " + confirmar);
         */

        dato.close();
    }
}
