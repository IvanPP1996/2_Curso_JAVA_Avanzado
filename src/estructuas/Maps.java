package estructuas;

// Libreria para crear y usar los MAps (Diccionarios)
import java.util.HashMap;

public class Maps {
    public static void main(String[] args) {

        // Declaración y creación
        HashMap<String, String> nombres = new HashMap<>();
        var numeros = new HashMap<Integer, String>();

        // Tamaño
        System.out.println(nombres.size());
        System.out.println(numeros.size());

        // Añadir elementos
        nombres.put("Correo", "JavierPP@gmail.com");
        nombres.put("Telefono", "315485744");
        nombres.put("Nombre", "Javier");

        System.out.println(nombres.size());
        System.out.println(nombres);

        nombres.putIfAbsent("Clase", "javaScript");
        System.out.println(nombres);

        // Modificar un elemento de Maps
        nombres.put("Telefono", "122222");
        System.out.println(nombres);

        nombres.replace("Correo", "jp@gmail.com");
        System.out.println(nombres);

        // Acceder a los elementos
        System.out.println(nombres.get("Telefono"));
        System.out.println(nombres.get("Direccion"));

        // Verificar elementos
        System.out.println(nombres.containsKey("Telefono")); // true
        System.out.println(nombres.containsKey("Direccion")); // false

        System.out.println(nombres.containsValue("Javier")); // true

        // Eliminar un elemento
        System.out.println((nombres.remove("Telefono")));
        System.out.println(nombres);

        // Limpiar Maps
        nombres.clear();
        System.out.println(nombres);

    }

}
