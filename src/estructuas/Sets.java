package estructuas;

// Libreria para usar sets
import java.util.HashSet;

public class Sets {
    public static void main(String[] args) {

        // Declaración y creación
        HashSet<String> nombres = new HashSet<>();
        var numeros = new HashSet<Integer>();

        // Tamaño
        System.out.println(nombres.size());
        System.out.println(numeros.size());

        // Añadir elementos
        nombres.add("Doce");
        nombres.add("inicio");
        nombres.add("Como");
        nombres.add("A tal cual");
        System.out.println(nombres.size());

        // Acceder a los elementos
        System.out.println(nombres);

        // Buscar elementos
        System.out.println(nombres.contains("inicio"));
        System.out.println(nombres.contains("Brais"));

        // Eliminar elementos
        nombres.remove("inicio");
        System.out.println(nombres);

        // Que pasa si meto unduplicado
        nombres.add("Genial");
        nombres.add("Genial");
        nombres.add("Genial");
        System.out.println(nombres); // Solo muestra un genial porque no deja duplicar

        // Conjuntos añadir un set a otro

        var paises = new HashSet<String>();
        paises.add("Colombia");
        paises.add("España");
        paises.add("EEUU");
        paises.add("Canada");

        nombres.addAll(paises);
        System.out.println(nombres);

        nombres.removeAll(paises);
        System.out.println(nombres);

        paises.add("Colombia");
        paises.add("España");
        paises.add("EEUU");
        paises.add("Canada");
        nombres.addAll(paises);
        nombres.retainAll(paises);
        System.out.println(nombres);

    }

}
