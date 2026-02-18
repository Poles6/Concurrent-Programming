package producer_consumer;

public class Consumidor extends Thread {
    private final int id;
    private Almacen buf;

    public Consumidor(int id, Almacen buf) {
        this.id = id;
        this.buf = buf;
    }

    @Override
    public void run() {
        for (int n = 0; n < 10; n++) {
            System.out.println("producer_consumer.Consumidor " + id + " extrae " + buf.extraer());
        }
        System.out.println("Thread " + id + " finished.");
    }
}
