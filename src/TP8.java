/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import parte2.EdadInvalidaException;
import tp8.ecommerce.Cliente;
import tp8.ecommerce.PagoConDescuento;
import tp8.ecommerce.Pedido;
import tp8.ecommerce.Producto;
import tp8.ecommerce.TarjetaCredito;

/**
 *
 * @author sofim
 */
public class TP8 {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {

        //Parte 1
        Cliente cliente = new Cliente("Pepe");
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Auriculares", 5000));
        pedido.agregarProducto(new Producto("Mouse", 3000));

        System.out.println("Total pedido: $" + pedido.calcularTotal());
        pedido.cambiarEstado("En preparación");

        PagoConDescuento metodoPago = new TarjetaCredito();
        double totalConDescuento = metodoPago.aplicarDescuento(pedido.calcularTotal());
        metodoPago.procesarPago(totalConDescuento);

        //Parte 2
        Scanner sc = new Scanner(System.in);

        //Ejercicio 1
        try {
            System.out.print("Ingrese el dividendo: ");
            int a = sc.nextInt();
            System.out.print("Ingrese el divisor: ");
            int b = sc.nextInt();
            System.out.println("Resultado: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir por cero.");
        }

        // Ejercicio 2
        try {
            sc.nextLine();
            System.out.print("\nIngrese un número en texto: ");
            String texto = sc.nextLine();
            int numero = Integer.parseInt(texto);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: el texto no es un número válido.");
        }


        // Ejercicio 3
        try {
            System.out.print("\nIngrese nombre del archivo: ");
            String archivo = sc.nextLine();
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: el archivo no existe.");
        } catch (IOException e) {
            System.out.println("Error de lectura del archivo.");
        }


        // Ejercicio 4
        try {
            System.out.print("\nIngrese edad: ");
            int edad = sc.nextInt();
            validarEdad(edad);
            System.out.println("Edad válida.");
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Ejercicio 5
        System.out.println("\nLeyendo archivo con try-with-resources...");
        try (BufferedReader br = new BufferedReader(new FileReader("ejemplo.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo con try-with-resources.");
        } finally {
            System.out.println("Finalizando lectura de archivo.");
        }

        sc.close();
    }

    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("La edad ingresada no es válida.");
        }
    }
}
