import java.util.Scanner;

public class Ejercicios_Condicionales_4 {
    public static void main(String[] args) {

        Scanner dato = new Scanner(System.in);

        // 1. Establece la edad de un usuario y muestra si puede votar (mayor o igual a
        // 18).
        /*
         * System.out.print("Ingresa tu edad para saber si puedes votar: ");
         * int edad = dato.nextInt();
         * 
         * String accion = (edad >= 18) ? "Eres mayor de edad puedes votar" :
         * "Eres menor de edad no puedes votar";
         * System.out.println(accion);
         */

        // 2. Declara dos números y muestra cuál es mayor, o si son iguales.
        /*
         * System.out.print("Ingresa un número: ");
         * double num1 = dato.nextDouble();
         * System.out.print("Ingresa otro número: ");
         * double num2 = dato.nextDouble();
         * 
         * if (num1 > num2) {
         * System.out.println("El número (" + num1 + ") es mayor que el número (" + num2
         * + ")");
         * } else if (num1 == num2) {
         * System.out.println("Los números (" + num1 + ") y (" + num2 +
         * ") son iguales");
         * } else {
         * System.out.println("El número (" + num2 + ") es mayor que el número (" + num1
         * + ")");
         * }
         */

        // 3. Dado un número, verifica si es positivo, negativo o cero.
        /*
         * System.out.print("Ingresa un número: ");
         * double num = dato.nextDouble();
         * 
         * if (num == 0) {
         * System.out.print("El numero es 0");
         * } else if (num >= 1) {
         * System.out.println("El número es positivo");
         * } else {
         * System.out.println("El número es negativo");
         * }
         */

        // 4. Crea un programa que diga si un número es par o impar.
        /*
         * System.out.print("Ingresa un número: ");
         * double num = dato.nextDouble();
         * 
         * String valor = (num % 2 == 0) ? "El numero " + num + " es par" : "El numero "
         * + num + " es impar";
         * System.out.println(valor);
         */

        // 5. Verifica si un número está en el rango de 1 a 100.
        /*
         * System.out.print("Ingresa un número: ");
         * double num = dato.nextDouble();
         * 
         * String valor = (num >= 1 && num <= 100) ? "El numero " + num +
         * " esta en el rango de 1-100"
         * : "El numero " + num + " no esta en el rango de 1-100";
         * System.out.println(valor);
         */

        // 6. Declara una variable con el día de la semana (1-7) y muestra su nombre con
        // switch.
        /*
         * System.out.print(
         * "Ingresa un número para saber el día de la semana.\nRecuerda que empieza desde el domingo = 1 y termina sabado = 7\nIngresa el número: "
         * );
         * int dia = dato.nextInt();
         * 
         * switch (dia) {
         * case 1:
         * System.out.println("Es domingo");
         * break;
         * case 2:
         * System.out.println("Es Lunes");
         * break;
         * case 3:
         * System.out.println("Es Martes");
         * break;
         * case 4:
         * System.out.println("Es Miercoles");
         * break;
         * case 5:
         * System.out.println("Es Jueves");
         * break;
         * case 6:
         * System.out.println("Es Viernes");
         * break;
         * case 7:
         * System.out.println("Es Sabado");
         * break;
         * default:
         * System.out.
         * println("La opción que eligio no esta entre las opciones, vuelva a intentar"
         * );
         * break;
         * }
         */

        // 7. Simula un sistema de notas: muestra "Sobresaliente", "Aprobado" o
        // "Reprobado" según la nota (0-100).
        /*
         * System.out.print("Ingrese la nota del estudiante: ");
         * double nota = dato.nextDouble();
         * 
         * if (nota >= 95 && nota <= 100) {
         * System.out.println("Superior");
         * } else if (nota <= 94 && nota >= 80) {
         * System.out.println("Sobresaliente");
         * } else if (nota <= 79 && nota >= 70) {
         * System.out.println("Aprobado");
         * } else if (nota <= 69 && nota >= 0) {
         * System.out.println("Reprobado");
         * } else {
         * System.out.println(
         * "La nota que ingreso no es valida dentro del sistema de notas de (0 - 100).\nLa nota que ingreso fue: "
         * + nota);
         * }
         */

        // 8. Escribe un programa que determine si puedes entrar al cine: debes tener al
        // menos 15 años o ir acompañado.
        /*
         * System.out.print("Ingresa su edad: ");
         * int edad = dato.nextInt();
         * 
         * if (edad <= 14) {
         * dato.nextLine();
         * System.out.print("¿Estas con acompañante? ");
         * String acom = dato.nextLine();
         * String acomMinus = acom.toLowerCase();
         * String opcion2 = (acomMinus.equals("si")) ? "Puedes ingresar al cine"
         * :
         * "No puedes ingresar al cine porque eres menor de 15 años y no tienes acompañante"
         * ;
         * System.out.println(opcion2);
         * } else {
         * System.out.println("Puedes ingresar sin problema");
         * }
         */

        // 9. Crea un programa que diga si una letra es vocal o consonante.
        /*
         * System.out.print("Ingresa una letra: ");
         * char letra = dato.next().charAt(0);
         * 
         * String opcion = ("aeiouAEIOU".indexOf(letra) != -1) ? "Es una vocal" :
         * "Es una consonante";
         * System.out.println(opcion);
         */

        // 10. Usa tres variables a, b, c y muestra cuál es el mayor de las tres.
        /*
         * int a = 3334;
         * int b = 3334;
         * int c = 3334;
         * 
         * if (a > b && a > c) {
         * System.out.println(a + " es mayor que b y c");
         * } else if (b > a && b > c) {
         * System.out.println(b + " es mayor que a y c");
         * } else if (c > a && c > b) {
         * System.out.println(c + " es mayor que a y b");
         * } else {
         * System.out.println("a, b y c son iguales");
         * }
         */

        dato.close();
    }
}
