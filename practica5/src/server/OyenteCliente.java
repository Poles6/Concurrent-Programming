package server;

import messages.Mensaje;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class OyenteCliente extends Thread {
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public OyenteCliente(ObjectInputStream in, ObjectOutputStream out) {
        this.in = in;
        this.out = out;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // Leer el mensaje enviado por el cliente
                Mensaje m = (Mensaje) in.readObject();

                // Procesar según el tipo
                switch (m.getTipo()) {
                    case Mensaje.CONFIRMACION_CONEXION:
                        System.out.println("Servidor: Recibida confirmación de conexión del cliente.");
                        // Aquí se pueden enviar otros mensajes o realizar acciones
                        break;
                    case Mensaje.CONFIRMACION_LISTA_USUARIOS:
                        System.out.println("Servidor: Recibida confirmación de lista de usuarios.");
                        break;
                    case Mensaje.PEDIR_PRODUCTO_CLIENTE:
                        System.out.println("Servidor: Recibido pedido de producto desde el cliente.");
                        break;
                    case Mensaje.PREPARADO_SERVIDOR_CLIENTE:
                        System.out.println("Servidor: Cliente preparado para la comunicación p2p.");
                        break;
                    // Otros casos de mensajes provenientes del cliente
                    default:
                        System.out.println("Servidor: Mensaje desconocido recibido (" + m.getTipo() + ").");
                        break;
                }
            }
        } catch (Exception e) {
            System.err.println("Error en la comunicación con un cliente: " + e.getMessage());
        } finally {
            try {
                in.close();
                out.close();
            } catch (Exception ex) {
                // Ignorar errores de cierre
            }
        }
    }
}
