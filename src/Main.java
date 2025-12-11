// TIP: Ppara ejecutar este codigo presiona el boton "Run" o da clic en el icono del boton play en margen.
/**
 * Clase principal del proyecto.
 * Aqui se muestran ejemplos del uso de tipos de datos primitivos en java.
 * y algunas operaciones basicas: aritmeticas, logicas y conversiones (casting).
 *
 * @author Luis
 * @version 1.0
 */

public class Main {
    /** Metodo principal de la aplicacion.
     *
     * @param args Argumentos de linea de comandos. En este ejemplo no se utilizan.
     */
    public static void manin(String[] args){

        //=============================================================
        //=== TIPOS DE DATOS PRIMITIVOS EN JAVA (Los mas basicos)...===
        //=============================================================

        // byte: entero pequeño (-128 a 127). Se usa cuando se necesita ahorrar memoria.
        byte edad = 25;
        System.out.println("byte edad = " + edad);
        // short: entero de tamaño mediano (-32,768 a 32,767).

        short anio= 2025;
        System.out.println("short año = " + anio);

        // int: entero mas usado en java. Permite valores grandes.
        int poblacionCiudad = 1500000;
        System.out.println("int poblacion ciudad = " + poblacionCiudad);

        // float: numero decimal de precision simple. Debe terminar con ´f´.
        float precio = 99.99f;
        System.out.println("float precio = " + precio);

        // double: numero decimal de mayor precision. Es el tipo decimal por defecto.
        double pi = 3.141592653589793;
        System.out.println("doble pi = " + pi);

        // char: almacena un solo caracter (letras, simbolos).
        char inicial = 'C';
        System.out.println("char inicial = " + inicial);

        // boolean: alamcena valores logicos (true o false).
        boolean esJavaGenial = true;
        System.out.println("boolean es Java genail = " + esJavaGenial);

        // =========================================
        // === OPERACIONES ARITMETICAS Y LOGICAS ===
        // =========================================

        // Suma: cuando se usa byte o short en operaciones, Java los convierte a int.

        int suma = edad + anio;
        System.out.println("\nOperacion Suma: edad + año = " + suma);

        // Resta:
        int resta = anio - edad;
        System.out.println("\nOperacion Resta: año - edad = " + resta);

        // Division:
        double division = pi / 2;
        System.out.println("\nOperacion Division = pi / 2 " + division);

        // Multiplicacion
        double multiplicacion = pi * 2;
        System.out.println("Operacion Multiplicacion: pi * 2 = " + multiplicacion);

        // Comparacion Logica (>):
        boolean comparacion = poblacionCiudad > 1_000_000;
        System.out.println("\n¿La poblacion de la ciudad es mayor a 1,000,000? " + comparacion);

        // ===============================
        // ===  CONVERSIONES (CASTING) ===
        // ===============================

        // Conversion explisita: float - int
        // Se "trunca" el decimal, no redondea.
        int precioEntero = (int) precio; //99.99 - 99
        System.out.println("\nCasting float -> int, precioEntero = " + precioEntero);

    }
}