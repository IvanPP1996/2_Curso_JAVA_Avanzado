package estructuas;

// Libreria para usar Listas (ArrayList)
import java.util.ArrayList;

public class Listas {

    public static void main(String[] args) {

        // Declaración y creación
        ArrayList<String> nombre = new ArrayList<>();
        var numero = new ArrayList<Integer>();

        // Tamaño de la Lista
        System.out.println(nombre.size());
        System.out.println(numero.size());

        // Añadir elementos
        nombre.add("Doce");
        nombre.add("inicio");
        nombre.add("Como");
        System.out.println(nombre.size());

        // Acceder a los elementos
        System.out.println(nombre.getFirst());
        System.out.println(nombre.get(1));
        System.out.println(nombre.getLast());

        // Modificar los elementos
        nombre.set(2, "Adios por todo");
        System.out.println(nombre.getLast());

        // Eliminar elementos
        nombre.remove(2);

        // Buscar elementos
        System.out.println(nombre.contains("inicio"));
        System.out.println(nombre.contains("con dioses y vida"));

        // Limpiar arraylist
        nombre.clear();
        System.out.println(nombre.size());

    }
}
