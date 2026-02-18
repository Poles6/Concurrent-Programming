package messages;

import java.io.Serializable;

public abstract class Mensaje implements Serializable {
    // Constantes para mensajes enviados por el SERVIDOR
    public static final int CONEXION = 1;
    public static final int LISTA_USUARIOS = 2;
    public static final int PEDIR_PRODUCTO = 3;
    public static final int PREPARADO_CLIENTE_SERVIDOR = 4;
    public static final int CERRAR_CONEXION = 5;

    // Constantes para mensajes enviados por el CLIENTE
    public static final int CONFIRMACION_CONEXION = 11;
    public static final int CONFIRMACION_LISTA_USUARIOS = 12;
    public static final int PEDIR_PRODUCTO_CLIENTE = 13;
    public static final int PREPARADO_SERVIDOR_CLIENTE = 14;

    private int tipo;

    public Mensaje(int tipo){
        this.tipo = tipo;
    }

    public int getTipo(){
        return this.tipo;
    }
}
