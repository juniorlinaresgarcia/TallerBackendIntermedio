package colecciones;

import java.util.*;

public class Implementaciones {
    public static void main(String[] args) {
        // LIST: ArrayList vs LinkedList
        List<String> carritoArray = new ArrayList<>();
        List<String> carritoLinked = new LinkedList<>();

        carritoArray.add("Laptop");
        carritoArray.add("Mouse");
        carritoArray.add("Laptop"); // duplicado permitido

        carritoLinked.add("Laptop");
        carritoLinked.add("Mouse");
        carritoLinked.add(1, "Teclado"); // inserción eficiente en medio

        System.out.println("ArrayList (carrito con duplicados): " + carritoArray);
        System.out.println("LinkedList (carrito con inserción intermedia): " + carritoLinked);

        // SET: HashSet vs TreeSet
        Set<String> promocionesHash = new HashSet<>();
        Set<String> promocionesTree = new TreeSet<>();

        promocionesHash.add("Laptop");
        promocionesHash.add("Mouse");
        promocionesHash.add("Laptop"); // ignorado

        promocionesTree.add("Laptop");
        promocionesTree.add("Mouse");
        promocionesTree.add("Laptop"); // ignorado

        System.out.println("\nHashSet (promos sin orden): " + promocionesHash);
        System.out.println("TreeSet (promos ordenadas): " + promocionesTree);

        // MAP: HashMap vs TreeMap
        Map<String, Double> preciosHash = new HashMap<>();
        Map<String, Double> preciosTree = new TreeMap<>();

        preciosHash.put("Laptop", 1200.0);
        preciosHash.put("Mouse", 25.0);
        preciosHash.put("Teclado", 45.0);

        preciosTree.put("Laptop", 1200.0);
        preciosTree.put("Mouse", 25.0);
        preciosTree.put("Teclado", 45.0);

        System.out.println("\nHashMap (precios sin orden):");
        preciosHash.forEach((producto, precio) -> System.out.println(producto + " → $" + precio));

        System.out.println("\nTreeMap (precios ordenados por producto):");
        preciosTree.forEach((producto, precio) -> System.out.println(producto + " → $" + precio));
    }
}