package client;

import messages.Mensaje;

import java.io.ObjectInputStream;

public class OyenteServidor extends Thread implements Runnable {
    private ObjectInputStream in;

    public OyenteServidor(ObjectInputStream in) {
        this.in = in;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // Leer mensajes enviados desde el servidor
                Mensaje m = (Mensaje) in.readObject();
                // Procesar según el tipo de mensaje recibido
                switch(m.getTipo()){
                    case Mensaje.CONEXION:
                        System.out.println("Cliente: Recibido mensaje de conexión desde el servidor.");
                        break;
                    case Mensaje.LISTA_USUARIOS:
                        System.out.println("Cliente: Recibida lista de usuarios.");
                        break;
                    case Mensaje.PEDIR_PRODUCTO:
                        System.out.println("Cliente: Servidor solicita producto.");
                        break;
                    case Mensaje.PREPARADO_CLIENTE_SERVIDOR:
                        System.out.println("Cliente: Servidor informa que está preparado para comunicación p2p.");
                        break;
                    case Mensaje.CERRAR_CONEXION:
                        System.out.println("Cliente: Servidor cierra la conexión.");
                        return; // salir del bucle y terminar el hilo
                    default:
                        System.out.println("Cliente: Mensaje desconocido recibido (" + m.getTipo() + ").");
                        break;
                }
            }
        } catch (Exception e) {
            System.err.println("Error en la comunicación con el servidor: " + e.getMessage());
        } finally {
            try {
                in.close();
            } catch (Exception ex) {
                // Ignorar errores de cierre
            }
        }
    }
}
