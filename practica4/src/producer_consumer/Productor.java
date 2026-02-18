package producer_consumer;

import Main.Producto;

public class Productor extends Thread {
    private final int id;
    private Almacen buf;

    public Productor(int id, Almacen buf) {
        this.id = id;
        this.buf = buf;
    }

    @Override
    public void run() {
        for (int n = 0; n < 10; n++){
            System.out.println("Productor " + id + " produce");
            buf.almacenar(new Producto(id));
        }
        System.out.println("Thread " + id + " finished.");
    }
}
