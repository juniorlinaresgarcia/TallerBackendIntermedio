package programacionfuncional;

import java.util.*;
import java.util.function.*;

public class InterfazFuncionalDemo {
    public static void main(String[] args) {
        List<String> clientes = Arrays.asList("Ana", "Luis", "Carlos", "Eva", "Leo");

        // Predicate: filtrar nombres con más de 3 letras
        Predicate<String> filtro = nombre -> nombre.length() > 3;

        // Function: transformar a mayúsculas
        Function<String, String> transformar = String::toUpperCase;

        // Consumer: imprimir cada nombre
        Consumer<String> imprimir = nombre -> System.out.println("Cliente: " + nombre);

        // Stream funcional: filtrar, transformar, imprimir
        clientes.stream()
                .filter(filtro)
                .map(transformar)
                .forEach(imprimir);
    }
}