/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;

public class NewMain {

    static String[] historial = new String[50];
    static int contadorHistorial = 0;

    public static void main(String[] args) {

        probarReto1();
        probarReto2();
        probarReto3();
        probarReto4();
        probarReto5();
        probarReto6();

    }

    // =========================================================
    // RETO 01 -SALUDADOR
    // =========================================================

    public static void saludar(String nombre, int edad) {

        System.out.println(
                "¡Hola " + nombre + "! Tienes " + edad + " años."
        );
    }

    public static String obtenerSaludo(int hora) {

        if (hora >= 0 && hora <= 11) {

            return "Buenos días";

        } else if (hora >= 12 && hora <= 17) {

            return "Buenas tardes";

        } else if (hora >= 18 && hora <= 23) {

            return "Buenas noches";
        }

        return "Hora inválida";
    }

    public static void saludarCompleto(
            String nombre,
            int edad,
            int hora
    ) {

        String saludo = obtenerSaludo(hora);

        System.out.println(saludo);

        saludar(nombre, edad);

        System.out.println();
    }

    public static void probarReto1() {

        System.out.println("\n========== RETO 01 ==========\n");

        saludarCompleto("Carlos", 20, 8);

        saludarCompleto("Laura", 25, 15);

        saludarCompleto("Andrés", 30, 21);
    }

    // =========================================================
    // RETO 02 - ESTADÍSTICAS DE NOTAS
    // =========================================================

    public static double calcularPromedio(int[] notas) {

        int suma = 0;

        for (int nota : notas) {

            suma += nota;
        }

        return (double) suma / notas.length;
    }

    public static int buscarMaximo(int[] notas) {

        int maximo = notas[0];

        for (int nota : notas) {

            if (nota > maximo) {

                maximo = nota;
            }
        }

        return maximo;
    }

    public static int buscarMinimo(int[] notas) {

        int minimo = notas[0];

        for (int nota : notas) {

            if (nota < minimo) {

                minimo = nota;
            }
        }

        return minimo;
    }

    public static int contarAprobados(
            int[] notas,
            int notaMinima
    ) {

        int contador = 0;

        for (int nota : notas) {

            if (nota >= notaMinima) {

                contador++;
            }
        }

        return contador;
    }

    public static void mostrarReporte(
            String[] nombres,
            int[] notas
    ) {

        System.out.printf(
                "%-15s %-10s %-15s%n",
                "Nombre",
                "Nota",
                "Estado"
        );

        for (int i = 0; i < nombres.length; i++) {

            String estado =
                    notas[i] >= 60
                    ? "Aprobado"
                    : "Reprobado";

            System.out.printf(
                    "%-15s %-10d %-15s%n",
                    nombres[i],
                    notas[i],
                    estado
            );
        }
    }

    public static void probarReto2() {

        System.out.println("\n========== RETO 02 ==========\n");

        String[] nombres = {
            "Ana",
            "Luis",
            "Pedro",
            "Sofia",
            "Marta"
        };

        int[] notas = {
            80,
            55,
            90,
            62,
            40
        };

        mostrarReporte(nombres, notas);

        System.out.println();

        System.out.println(
                "Promedio: "
                + calcularPromedio(notas)
        );

        System.out.println(
                "Nota máxima: "
                + buscarMaximo(notas)
        );

        System.out.println(
                "Nota mínima: "
                + buscarMinimo(notas)
        );

        System.out.println(
                "Aprobados: "
                + contarAprobados(notas, 60)
        );
    }

    // =========================================================
    // RETO 03 - VALIDADOR DE CONTRASEÑAS
    // =========================================================

    public static boolean tieneLongitudMinima(
            String pass,
            int min
    ) {

        return pass.length() >= min;
    }

    public static boolean tieneMayuscula(String pass) {

        for (char c : pass.toCharArray()) {

            if (Character.isUpperCase(c)) {

                return true;
            }
        }

        return false;
    }

    public static boolean tieneMinuscula(String pass) {

        for (char c : pass.toCharArray()) {

            if (Character.isLowerCase(c)) {

                return true;
            }
        }

        return false;
    }

    public static boolean tieneDigito(String pass) {

        for (char c : pass.toCharArray()) {

            if (Character.isDigit(c)) {

                return true;
            }
        }

        return false;
    }

    public static boolean tieneCaracterEspecial(
            String pass
    ) {

        String especiales = "!@#$%&*";

        for (char c : pass.toCharArray()) {

            if (especiales.contains(
                    String.valueOf(c)
            )) {

                return true;
            }
        }

        return false;
    }

    public static String evaluarContrasena(
            String pass
    ) {

        int reglas = 0;

        if (!tieneLongitudMinima(pass, 8)) {

            return "Débil";
        }

        if (tieneMayuscula(pass)) {

            reglas++;
        }

        if (tieneMinuscula(pass)) {

            reglas++;
        }

        if (tieneDigito(pass)) {

            reglas++;
        }

        if (tieneCaracterEspecial(pass)) {

            reglas++;
        }

        if (reglas == 4) {

            return "Fuerte";

        } else if (reglas >= 2) {

            return "Media";
        }

        return "Débil";
    }

    public static void probarReto3() {

        System.out.println("\n========== RETO 03 ==========\n");

        String[] pruebas = {
            "abc",
            "password",
            "Password1",
            "Java2025",
            "Java@2025"
        };

        for (String pass : pruebas) {

            System.out.println(
                    pass
                    + " -> "
                    + evaluarContrasena(pass)
            );
        }
    }

    // =========================================================
    // RETO 04 - ORDENADOR Y BUSCADOR
    // =========================================================

    public static void intercambiar(
            int[] arr,
            int i,
            int j
    ) {

        int temp = arr[i];

        arr[i] = arr[j];

        arr[j] = temp;
    }

    public static void bubbleSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (
                    int j = 0;
                    j < arr.length - 1 - i;
                    j++
            ) {

                if (arr[j] > arr[j + 1]) {

                    intercambiar(arr, j, j + 1);
                }
            }
        }
    }

    public static int busquedaLineal(
            int[] arr,
            int objetivo
    ) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == objetivo) {

                return i;
            }
        }

        return -1;
    }

    public static int busquedaBinaria(
            int[] arr,
            int objetivo
    ) {

        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (arr[medio] == objetivo) {

                return medio;
            }

            if (arr[medio] < objetivo) {

                inicio = medio + 1;

            } else {

                fin = medio - 1;
            }
        }

        return -1;
    }

    public static void mostrarArray(
            int[] arr,
            String etiqueta
    ) {

        System.out.println(
                etiqueta
                + ": "
                + Arrays.toString(arr)
        );
    }

    public static void probarReto4() {

        System.out.println("\n========== RETO 04 ==========\n");

        int[] numeros = {
            9,
            3,
            7,
            1,
            5,
            8
        };

        mostrarArray(numeros, "Original");

        bubbleSort(numeros);

        mostrarArray(numeros, "Ordenado");

        System.out.println(
                "Búsqueda lineal índice: "
                + busquedaLineal(numeros, 7)
        );

        System.out.println(
                "Búsqueda binaria índice: "
                + busquedaBinaria(numeros, 7)
        );
    }

    // =========================================================
    // RETO 05 - INVENTARIO MODULAR
    // =========================================================

    public static void mostrarInventario(
            String[] prods,
            int[] precios
    ) {

        NumberFormat formato =
                NumberFormat.getCurrencyInstance(
                        new Locale("es", "CO")
                );

        System.out.printf(
                "%-5s %-15s %-15s%n",
                "N°",
                "Producto",
                "Precio"
        );

        for (int i = 0; i < prods.length; i++) {

            System.out.printf(
                    "%-5d %-15s %-15s%n",
                    i + 1,
                    prods[i],
                    formato.format(precios[i])
            );
        }
    }

    public static double calcularValorTotal(
            int[] precios
    ) {

        int suma = 0;

        for (int precio : precios) {

            suma += precio;
        }

        return suma;
    }

    public static int buscarProducto(
            String[] prods,
            String nombre
    ) {

        for (int i = 0; i < prods.length; i++) {

            if (
                    prods[i].equalsIgnoreCase(nombre)
            ) {

                return i;
            }
        }

        return -1;
    }

    public static String productoMasCaro(
            String[] prods,
            int[] precios
    ) {

        int indice = 0;

        for (int i = 1; i < precios.length; i++) {

            if (precios[i] > precios[indice]) {

                indice = i;
            }
        }

        return prods[indice];
    }

    public static int[] filtrarPorPrecio(
            int[] precios,
            int maximo
    ) {

        int contador = 0;

        for (int precio : precios) {

            if (precio <= maximo) {

                contador++;
            }
        }

        int[] filtrados = new int[contador];

        int indice = 0;

        for (int precio : precios) {

            if (precio <= maximo) {

                filtrados[indice++] = precio;
            }
        }

        return filtrados;
    }

    public static void aplicarDescuento(
            int[] precios,
            double porcentaje
    ) {

        for (int i = 0; i < precios.length; i++) {

            precios[i] -=
                    (int) (
                    precios[i]
                    * porcentaje
                    / 100
                    );
        }
    }

    public static void probarReto5() {

        System.out.println("\n========== RETO 05 ==========\n");

        String[] productos = {
            "Laptop",
            "Mouse",
            "Teclado",
            "Monitor",
            "Audifonos"
        };

        int[] precios = {
            2500000,
            45000,
            120000,
            890000,
            200000
        };

        mostrarInventario(productos, precios);

        System.out.println();

        System.out.println(
                "Valor total: "
                + calcularValorTotal(precios)
        );

        System.out.println(
                "Producto más caro: "
                + productoMasCaro(
                        productos,
                        precios
                )
        );

        System.out.println(
                "Índice Mouse: "
                + buscarProducto(
                        productos,
                        "mouse"
                )
        );

        int[] filtrados =
                filtrarPorPrecio(precios, 200000);

        mostrarArray(
                filtrados,
                "Precios <= 200000"
        );

        aplicarDescuento(precios, 10);

        System.out.println(
                "\nInventario con descuento:"
        );

        mostrarInventario(productos, precios);
    }

    // =========================================================
    // RETO 06 - CALCULADORA RECURSIVA
    // =========================================================

    public static int potencia(
            int base,
            int exp
    ) {

        if (exp == 0) {

            registrarOperacion(
                    "potencia("
                    + base
                    + ","
                    + exp
                    + ") = 1"
            );

            return 1;
        }

        int resultado =
                base * potencia(base, exp - 1);

        registrarOperacion(
                "potencia("
                + base
                + ","
                + exp
                + ") = "
                + resultado
        );

        return resultado;
    }

    public static int mcd(int a, int b) {

        if (b == 0) {

            registrarOperacion(
                    "mcd("
                    + a
                    + ","
                    + b
                    + ") = "
                    + a
            );

            return a;
        }

        int resultado = mcd(b, a % b);

        registrarOperacion(
                "mcd("
                + a
                + ","
                + b
                + ") = "
                + resultado
        );

        return resultado;
    }

    public static boolean esPrimo(int n) {

        boolean resultado =
                n > 1
                && esPrimoRecursivo(n, 2);

        registrarOperacion(
                "esPrimo("
                + n
                + ") = "
                + resultado
        );

        return resultado;
    }

    private static boolean esPrimoRecursivo(
            int n,
            int divisor
    ) {

        if (divisor > Math.sqrt(n)) {

            return true;
        }

        if (n % divisor == 0) {

            return false;
        }

        return esPrimoRecursivo(
                n,
                divisor + 1
        );
    }

    public static void generarSerieFibonacci(
            int n
    ) {

        System.out.print("Fibonacci: ");

        for (int i = 0; i < n; i++) {

            System.out.print(
                    fibonacci(i) + " "
            );
        }

        System.out.println();

        registrarOperacion(
                "Serie Fibonacci "
                + n
                + " términos"
        );
    }

    private static int fibonacci(int n) {

        if (n <= 1) {

            return n;
        }

        return fibonacci(n - 1)
                + fibonacci(n - 2);
    }

    public static void registrarOperacion(
            String operacion
    ) {

        if (contadorHistorial < historial.length) {

            historial[contadorHistorial++] =
                    operacion;
        }
    }

    public static void mostrarHistorial() {

        System.out.println(
                "\n===== HISTORIAL ====="
        );

        for (
                int i = 0;
                i < contadorHistorial;
                i++
        ) {

            System.out.println(
                    (i + 1)
                    + ". "
                    + historial[i]
            );
        }
    }

    public static void probarReto6() {

        System.out.println("\n========== RETO 06 ==========\n");

        System.out.println(
                "2^5 = "
                + potencia(2, 5)
        );

        System.out.println(
                "MCD(48,18) = "
                + mcd(48, 18)
        );

        System.out.println(
                "¿17 es primo? "
                + esPrimo(17)
        );

        generarSerieFibonacci(10);

        mostrarHistorial();
    }
}     
        
        
    
    

