import java.util.Scanner;
import java.util.Random;

public class Modularizacion {

    // Scanner estático para que todos los métodos puedan leer datos del usuario
    // sin necesidad de crear uno nuevo cada vez
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = -1; // Se inicializa en -1 para que el do-while arranque siempre

        // do-while: garantiza que el menú se muestre AL MENOS una vez
        // y sigue repitiéndose hasta que el usuario elija 0 (salir)
        do {
            System.out.println("\n=================================");
            System.out.println("         MENU PRINCIPAL          ");
            System.out.println("=================================");
            System.out.println("  1. Calculadora basica");
            System.out.println("  2. Validacion de contrasena");
            System.out.println("  3. Numeros primos");
            System.out.println("  4. Suma de numeros pares");
            System.out.println("  5. Conversion de temperatura");
            System.out.println("  6. Contador de vocales");
            System.out.println("  7. Calculo de factorial");
            System.out.println("  8. Juego de adivinanza");
            System.out.println("  9. Paso por referencia");
            System.out.println(" 10. Tabla de multiplicar");
            System.out.println("  0. Salir");
            System.out.println("=================================");
            System.out.print("  Elige una opcion: ");

            opcion = leerEntero();

            // switch: según la opción elegida, llama al método correspondiente
            switch (opcion) {
                case 1:  calculadoraBasica();      break;
                case 2:  validacionContrasena();   break;
                case 3:  numerosPrimos();          break;
                case 4:  sumaNumerosPares();       break;
                case 5:  conversionTemperatura();  break;
                case 6:  contadorVocales();        break;
                case 7:  calculoFactorial();       break;
                case 8:  juegoAdivinanza();        break;
                case 9:  pasoReferencia();         break;
                case 10: tablaMultiplicar();       break;
                case 0:  System.out.println("\nHasta luego!"); break;
                default: System.out.println("\nOpcion no valida. Intenta de nuevo.");
            }

        } while (opcion != 0);
    }

    // -------------------------------------------------
    // MÉTODOS DE UTILIDAD
    // Usan try-catch: si el usuario escribe algo que NO
    // es un número, el programa NO se rompe, sino que
    // pide el dato de nuevo.
    // -------------------------------------------------

    static int leerEntero() {
        while (true) {
            try {
                // Intenta convertir lo que escribió el usuario a entero
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                // Si falla (escribió letras por ejemplo), pide de nuevo
                System.out.print("Entrada invalida. Ingresa un numero entero: ");
            }
        }
    }

    static double leerDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada invalida. Ingresa un numero: ");
            }
        }
    }

    // -------------------------------------------------
    // EJERCICIO 1: Calculadora básica
    // Cada operación tiene su propio método (modularización)
    // -------------------------------------------------
    static void calculadoraBasica() {
        System.out.println("\n--- Calculadora basica ---");
        System.out.print("Ingresa el primer numero: ");
        double a = leerDouble();
        System.out.print("Ingresa el segundo numero: ");
        double b = leerDouble();

        System.out.println("1) Suma  2) Resta  3) Multiplicacion  4) Division");
        System.out.print("Elige una operacion: ");
        int op = leerEntero();

        switch (op) {
            case 1: System.out.printf("Resultado: %.2f%n", sumar(a, b));        break;
            case 2: System.out.printf("Resultado: %.2f%n", restar(a, b));       break;
            case 3: System.out.printf("Resultado: %.2f%n", multiplicar(a, b));  break;
            case 4:
                // Validación especial: no se puede dividir entre cero
                if (b == 0) {
                    System.out.println("Error: no se puede dividir entre cero.");
                } else {
                    System.out.printf("Resultado: %.2f%n", dividir(a, b));
                }
                break;
            default: System.out.println("Operacion no valida.");
        }
    }

    static double sumar(double a, double b)       { return a + b; }
    static double restar(double a, double b)      { return a - b; }
    static double multiplicar(double a, double b) { return a * b; }
    static double dividir(double a, double b)     { return a / b; }

    // -------------------------------------------------
    // EJERCICIO 2: Validación de contraseña
    // Usa do-while: sigue pidiendo hasta que sea correcta
    // -------------------------------------------------
    static void validacionContrasena() {
        System.out.println("\n--- Validacion de contrasena ---");
        final String CONTRASENA_CORRECTA = "1234"; // final = constante, no cambia
        String intento;

        do {
            System.out.print("Ingresa la contrasena: ");
            intento = scanner.nextLine().trim();
            if (!intento.equals(CONTRASENA_CORRECTA)) {
                System.out.println("Contrasena incorrecta. Intenta de nuevo.");
            }
        } while (!intento.equals(CONTRASENA_CORRECTA));

        System.out.println("Acceso concedido.");
    }

    // -------------------------------------------------
    // EJERCICIO 3: Números primos
    // El método esPrimo() devuelve true o false (boolean)
    // -------------------------------------------------
    static void numerosPrimos() {
        System.out.println("\n--- Numeros primos ---");
        System.out.print("Ingresa un numero entero positivo: ");
        int n = leerEntero();

        if (esPrimo(n)) {
            System.out.println(n + " ES un numero primo.");
        } else {
            System.out.println(n + " NO es un numero primo.");
        }
    }

    static boolean esPrimo(int n) {
        if (n < 2) return false; // 0 y 1 no son primos
        // Solo se revisa hasta la raíz cuadrada de n (es más eficiente)
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false; // Si tiene divisor, no es primo
        }
        return true;
    }

    // -------------------------------------------------
    // EJERCICIO 4: Suma de números pares
    // El operador % (módulo) sirve para saber si es par:
    // si numero % 2 == 0, entonces es par
    // -------------------------------------------------
    static void sumaNumerosPares() {
        System.out.println("\n--- Suma de numeros pares ---");
        System.out.println("Ingresa numeros enteros (0 para terminar):");
        int suma = 0;
        int numero;

        while (true) {
            System.out.print("Numero: ");
            numero = leerEntero();
            if (numero == 0) break;     // Sale del ciclo si ingresa 0
            if (numero % 2 == 0) {      // Verifica si el número es par
                suma += numero;
            }
        }

        System.out.println("Suma de los numeros pares: " + suma);
    }

    // -------------------------------------------------
    // EJERCICIO 5: Conversión de temperatura
    // Un método por cada tipo de conversión
    // -------------------------------------------------
    static void conversionTemperatura() {
        System.out.println("\n--- Conversion de temperatura ---");
        System.out.println("1) Celsius a Fahrenheit");
        System.out.println("2) Fahrenheit a Celsius");
        System.out.print("Elige una opcion: ");
        int op = leerEntero();

        System.out.print("Ingresa la temperatura: ");
        double temp = leerDouble();

        switch (op) {
            case 1:
                System.out.printf("%.2f C = %.2f F%n", temp, celsiusAFahrenheit(temp));
                break;
            case 2:
                System.out.printf("%.2f F = %.2f C%n", temp, fahrenheitACelsius(temp));
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }

    static double celsiusAFahrenheit(double celsius)    { return celsius * 9.0 / 5.0 + 32; }
    static double fahrenheitACelsius(double fahrenheit) { return (fahrenheit - 32) * 5.0 / 9.0; }

    // -------------------------------------------------
    // EJERCICIO 6: Contador de vocales
    // toCharArray() convierte el texto en letras individuales
    // indexOf() busca si la letra está dentro del String de vocales
    // -------------------------------------------------
    static void contadorVocales() {
        System.out.println("\n--- Contador de vocales ---");
        System.out.print("Ingresa una cadena de texto: ");
        String texto = scanner.nextLine();
        System.out.println("Cantidad de vocales: " + contarVocales(texto));
    }

    static int contarVocales(String cadena) {
        int contador = 0;
        String vocales = "aeiouAEIOU"; // Incluye mayúsculas y minúsculas
        for (char c : cadena.toCharArray()) {
            if (vocales.indexOf(c) >= 0) { // Si la letra está en vocales, cuenta
                contador++;
            }
        }
        return contador;
    }

    // -------------------------------------------------
    // EJERCICIO 7: Cálculo de factorial
    // Usa long (no int) porque los factoriales crecen muy rápido
    // El factorial de 0 y 1 es 1 (el for no se ejecuta y devuelve 1)
    // -------------------------------------------------
    static void calculoFactorial() {
        System.out.println("\n--- Calculo de factorial ---");
        System.out.print("Ingresa un numero entero no negativo: ");
        int n = leerEntero();

        if (n < 0) {
            System.out.println("Error: el numero no puede ser negativo.");
        } else {
            System.out.println(n + "! = " + factorial(n));
        }
    }

    static long factorial(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i; // resultado = resultado * i
        }
        return resultado;
    }

    // -------------------------------------------------
    // EJERCICIO 8: Juego de adivinanza
    // nextInt(100) genera entre 0 y 99, por eso se suma 1
    // Usa do-while: siempre pide al menos un intento
    // -------------------------------------------------
    static void juegoAdivinanza() {
        System.out.println("\n--- Juego de adivinanza ---");
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1; // Numero entre 1 y 100
        int intento;
        int intentos = 0;

        System.out.println("Adivina el numero entre 1 y 100.");

        do {
            System.out.print("Tu intento: ");
            intento = leerEntero();
            intentos++;

            if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo. Intenta con un numero mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("Demasiado alto. Intenta con un numero menor.");
            }
        } while (intento != numeroSecreto); // Sale cuando adivina

        System.out.println("Correcto! Adivinaste en " + intentos + " intento(s).");
    }

    // -------------------------------------------------
    // EJERCICIO 9: Paso por referencia (simulado con array)
    // En Java los int se pasan por VALOR (copia), así que el
    // método no puede cambiar el original.
    // Con un arreglo int[] SÍ se pasa por referencia, por eso
    // los cambios dentro del método afectan al arreglo original.
    // -------------------------------------------------
    static void pasoReferencia() {
        System.out.println("\n--- Paso por referencia (intercambio) ---");
        System.out.print("Ingresa el primer numero: ");
        int a = leerEntero();
        System.out.print("Ingresa el segundo numero: ");
        int b = leerEntero();

        int[] valores = {a, b}; // Arreglo que contiene los dos valores
        System.out.println("Antes del intercambio  -> a=" + valores[0] + ", b=" + valores[1]);
        intercambiar(valores);
        System.out.println("Despues del intercambio -> a=" + valores[0] + ", b=" + valores[1]);
    }

    static void intercambiar(int[] valores) {
        // Se usa "temporal" para no perder un valor al hacer el intercambio
        int temporal = valores[0];
        valores[0] = valores[1];
        valores[1] = temporal;
    }

    // -------------------------------------------------
    // EJERCICIO 10: Tabla de multiplicar
    // printf formatea la salida para que se vea ordenada
    // %2d reserva 2 espacios para el número (alineación)
    // -------------------------------------------------
    static void tablaMultiplicar() {
        System.out.println("\n--- Tabla de multiplicar ---");
        System.out.print("Ingresa un numero entero: ");
        int n = leerEntero();
        generarTabla(n);
    }

    static void generarTabla(int n) {
        System.out.println("\nTabla del " + n + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %2d = %d%n", n, i, n * i);
        }
    }
}

