package programacionfuncional;

// Interfaz funcional
interface Operacion {
    int aplicar(int a, int b);
}

public class LambdaDemo {
    public static void main(String[] args) {
        // Lambda que suma dos números
        Operacion suma = (a, b) -> a + b;

        int resultado = suma.aplicar(5, 3);
        System.out.println("Resultado: " + resultado); // 8
    }
}
