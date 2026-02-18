package main;

import client.Cliente;
import server.Servidor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Seleccione el modo de ejecución:");
        System.out.println("1. Servidor");
        System.out.println("2. Cliente");
        System.out.print("Opción: ");

        int opcion = sc.nextInt();
        sc.nextLine(); // Consumir la línea pendiente

        switch (opcion) {
            case 1:
                System.out.println("Iniciando el Servidor...");
                Servidor.main(args);
                break;
            case 2:
                System.out.println("Iniciando el Cliente...");
                Cliente.main(args);
                break;
            default:
                System.out.println("Opción inválida. Debe escoger 1 o 2.");
                break;
        }
        sc.close();
    }
}