public class Strings {

    public static void main(String[] args) {

        // Strings
        /*
         * String name = "Brais";
         * System.out.println(name);
         */

        // Concatenación
        /*
         * String nombre = "Jorge";
         * String apellido = "Torres";
         * 
         * System.out.println(nombre + " " + apellido);
         */

        // length (longitud)
        /*
         * String frase = "Hola a todos los que quieren saber sobre Java";
         * System.out.println(frase.length());
         */

        // chartAt (obtener un caracter)
        /*
         * String frase = "Hola a todos los que quieren saber sobre Java";
         * System.out.println(frase.charAt(1));
         * System.out.println(frase.charAt(frase.length() - 1)); // Obtener ultimo
         * elemento de el string
         */

        // substring (obtener un caracter)
        /*
         * String frase = "Hola a todos los que quieren saber sobre Java";
         * System.out.println(frase.substring(2));
         * System.out.println(frase.substring(2, 30));
         */

        // toUpperCase (mayusculas) / toLowerCase (minusculas)
        /*
         * String frase = "Hola a todos los que quieren saber sobre Java";
         * System.out.println(frase.toUpperCase());
         * System.out.println(frase.toLowerCase());
         */

        // contains (comprobar si contiene algo)
        /*
         * String frase = "Hola a todos los que quieren saber sobre Java";
         * System.out.println(frase.contains("los que quieren"));
         * System.out.println(frase.contains("hola a t"));
         */

        // equals (forma de comparar si una frase es igual a otra comparando sus
        // objetos)
        /*
         * String frase = "Hola a todos los que quieren saber sobre Java";
         * 
         * System.out.println(frase.equals("todos los "));
         * System.out.println(frase.
         * equals("Hola a todos los que quieren saber sobre Java"));
         * System.out.println(frase.
         * equalsIgnoreCase("HOLA a todos los QUE quieren saber sobre Java")); // Ignora
         * si hay mayusculas o minusculas
         */

        // trim (eliminar espacios) y replace (remplanzo)
        /*
         * String frase =
         * "                Hola a todos los que quieren saber sobre Java             ";
         * System.out.println(frase.trim());
         * String frase2 = "Que paso ahora!!!!";
         * System.out.println(frase2.replace("Que", "Como"));
         */

        // format (Formatear un texto)
        String nombre = "Carlos";
        int edad = 34;

        System.out.println(String.format("Soy %s y tengo %d años.", nombre, edad));
    }
}
