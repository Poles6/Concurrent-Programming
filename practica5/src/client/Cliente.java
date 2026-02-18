package client;

import messages.Mensaje;
import messages.MensajeConfirmacionConexion;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce tu nombre de usuario: ");
        String username = sc.nextLine();

        try {
            String ip = InetAddress.getLocalHost().getHostAddress();
            Socket s = new Socket(ip, 999);
            System.out.println("Conectado al servidor...");

            ObjectOutputStream outC = new ObjectOutputStream(s.getOutputStream());
            ObjectInputStream inC = new ObjectInputStream(s.getInputStream());

            // Envía un mensaje de confirmación de conexión al servidor
            Mensaje confirmacion = new MensajeConfirmacionConexion();
            outC.writeObject(confirmacion);
            outC.flush();

            OyenteServidor os = new OyenteServidor(inC);
            os.start();

            sc.close();
        } catch (IOException e) {
            System.err.println("Error en la conexión con el servidor: " + e.getMessage());
        }
    }
}
