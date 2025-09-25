package programacionfuncional;

import java.util.*;
import java.util.stream.*;

public class StreamDemo {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Luis", "Carlos", "Eva");

        List<String> resultado = nombres.stream()
                .filter(n -> n.length() > 3)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(resultado); // [LUIS, CARLOS]
    }
}