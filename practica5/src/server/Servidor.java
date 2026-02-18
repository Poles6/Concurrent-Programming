package server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(999);
            System.out.println("Servidor iniciado en el puerto 999...");
            while(true){
                try {
                    Socket s = ss.accept();
                    System.out.println("Cliente conectado desde " + s.getInetAddress().getHostAddress());

                    ObjectOutputStream outS = new ObjectOutputStream(s.getOutputStream());
                    ObjectInputStream inS = new ObjectInputStream(s.getInputStream());

                    // Crear y arrancar el hilo que atenderá al cliente
                    OyenteCliente oc = new OyenteCliente(inS, outS);
                    oc.start();

                } catch (IOException e) {
                    System.err.println("Error al aceptar o procesar una conexión: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo iniciar el servidor: " + e.getMessage());
        }
    }
}
