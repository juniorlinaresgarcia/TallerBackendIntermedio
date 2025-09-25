package colecciones;

import java.util.*;

public class ColeccionesDemo {
    public static void main(String[] args) {
        // LIST: permite duplicados y mantiene el orden
        List<String> lista = new ArrayList<>();
        lista.add("Ana");
        lista.add("Luis");
        lista.add("Ana"); // duplicado permitido

        System.out.println("LISTA:");
        for (String nombre : lista) {
            System.out.println("- " + nombre);
        }

        // SET: no permite duplicados, no garantiza orden
        Set<String> conjunto = new HashSet<>();
        conjunto.add("Ana");
        conjunto.add("Luis");
        conjunto.add("Ana"); // ignorado

        System.out.println("\nSET:");
        for (String nombre : conjunto) {
            System.out.println("- " + nombre);
        }

        // MAP: clave única, cada clave apunta a un valor
        Map<String, Integer> mapa = new HashMap<>();
        mapa.put("Ana", 25);
        mapa.put("Luis", 30);
        mapa.put("Ana", 26); // sobrescribe el valor anterior

        System.out.println("\nMAP:");
        for (String clave : mapa.keySet()) {
            System.out.println("- " + clave + ": " + mapa.get(clave));
        }
    }
}
