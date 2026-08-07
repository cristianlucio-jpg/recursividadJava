package ejercicio01FactorialRecursivo;

import java.util.Scanner;

/**
 * Clase FactorialRecursivo.
 * 
 * Objetivo: Calcular el factorial de un número entero positivo usando recursividad.
 * 
 * Contenido temático:
 * - Recursividad.
 * - Funciones y procedimientos.
 * - Entrada de datos con Scanner.
 * 
 * Ejemplo:
 * Ingrese: 5 → Resultado: 120
 * 
 * @author Cristian Alexis Lucio Narvaéz
 */
public class factorialRecursivo {

    /**
     * Método recursivo que calcula el factorial de un número.
     * 
     * @param numero valor entero positivo
     * @return factorial del número
     */
    public static long calcularFactorial(int numero) {
        if (numero == 0 || numero == 1) {
            return 1; // caso base
        } else {
            return numero * calcularFactorial(numero - 1); // llamada recursiva
        }
    }

    /**
     * Método principal: solicita un número al usuario, calcula su factorial y muestra el resultado.
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numeroIngresado = teclado.nextInt();

        // Se calcula el factorial usando recursividad
        long factorialCalculado = calcularFactorial(numeroIngresado);

        // Se muestra el resultado
        System.out.println("El factorial de " + numeroIngresado 
        + " es: " + factorialCalculado);

        teclado.close(); // Se cierra el recurso Scanner
    }
}

