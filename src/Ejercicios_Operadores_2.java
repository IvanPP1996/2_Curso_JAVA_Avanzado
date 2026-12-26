import java.util.Scanner;

public class Ejercicios_Operadores_2 {
    public static void main(String[] args) {

        Scanner opcion = new Scanner(System.in);

        // 1. Crea una variable con el resultado de cada operación aritmética.

        /*
         * System.out.println("Ingrese el primer número: ");
         * int num1 = opcion.nextInt();
         * System.out.println("Ingrese el segundo número: ");
         * int num2 = opcion.nextInt();
         * 
         * int res = num1 + num2;
         * System.out.println(res);
         * res = num1 - num2;
         * System.out.println(res);
         * res = num1 * num2;
         * System.out.println(res);
         * res = num1 / num2;
         * System.out.println(res);
         * res = num1 % num2;
         * System.out.println(res);
         */

        // 2. Crea una variable para cada tipo de operación de asignación.

        /*
         * System.out.print("Ingresa un dato: ");
         * int a = opcion.nextInt();
         * System.out.print("Ingresa otro dato: ");
         * int b = opcion.nextInt();
         * 
         * int suma = a + b;
         * int resta = a - b;
         * int multi = a * b;
         * int div = a / b;
         * int mod = a % b;
         * 
         * System.out.println(suma + "\n" + resta + "\n" + multi + "\n" + div + "\n" +
         * mod);
         */

        // 3. Imprime 3 comparaciones verdaderas con diferentes operadores de
        // comparación.

        /*
         * System.out.print("Ingresa un dato: ");
         * int op1 = opcion.nextInt();
         * System.out.print("Ingresa otro dato: ");
         * int op2 = opcion.nextInt();
         * 
         * System.out.println(op1 >= op2);
         * System.out.println(op1 <= op2);
         * System.out.println(op1 == op2);
         */

        // 4. Imprime 3 comparaciones falsas con diferentes operadores de comparación.

        /*
         * System.out.print("Ingresa un dato: ");
         * int op3 = opcion.nextInt();
         * System.out.print("Ingresa otro dato: ");
         * int op4 = opcion.nextInt();
         * 
         * System.out.println(op3 > op4);
         * System.out.println(op3 < op4);
         * System.out.println(op3 != op4);
         */

        // 5. Utiliza el operador lógico and.

        /*
         * System.out.print("Ingresa un número: ");
         * int num_1 = opcion.nextInt();
         * System.out.print("Ingresa otro número: ");
         * int num_2 = opcion.nextInt();
         * 
         * System.out.println(num_1 >= num_2 && num_1 == num_2);
         * System.out.println(num_1 >= num_2 && num_1 < num_2);
         */

        // 6. Utiliza el operador lógico or.

        /*
         * System.out.print("Ingresa un número: ");
         * int num_3 = opcion.nextInt();
         * System.out.print("Ingresa otro número: ");
         * int num_4 = opcion.nextInt();
         * 
         * System.out.println(num_3 >= num_4 || num_3 == num_4);
         * System.out.println(num_3 >= num_4 || num_3 < num_4);
         */

        // 7. Combina ambos operadores lógicos.

        /*
         * System.out.print("Ingresa un número cualuiera: ");
         * double num1 = opcion.nextDouble();
         * System.out.print("Ingresa otro número cualuiera: ");
         * double num2 = opcion.nextDouble();
         * 
         * System.out.println((num1 >= num2 || num1 == num2) && (num1 > num2));
         */

        // 8. Añade alguna negación.

        /*
         * System.out.print("Ingresa un número cualquiera: ");
         * double num1 = opcion.nextDouble();
         * 
         * System.out.println(num1 != num1);
         */

        // 9. Imprime 3 ejemplos de uso de operadores unarios.

        /*
         * System.out.print("Ingresa un número: ");
         * int num = opcion.nextInt();
         * 
         * System.out.println(++num);
         * System.out.println(num++);
         * System.out.println(--num);
         */

        // 10. Combina operadores aritméticos, de comparación y lógicos.

        /*
         * System.out.print("Inggresa el primer número: ");
         * int num1 = opcion.nextInt();
         * System.out.print("Inggresa el segundo número: ");
         * int num2 = opcion.nextInt();
         * 
         * int suma = num1 + num2;
         * int mul = num1 * num2;
         * 
         * System.out.println((suma >= (mul - suma)) && ((mul * 4) >= (suma + mul)));
         */

        opcion.close();

    }
}
