package readers_writers;

import Main.Producto;

import java.util.Random;

public class Escritor extends Thread {
    private final int id;
    private Libreria buf;
    private final Random rand;

    public Escritor(int id, Libreria buf) {
        this.id = id;
        this.buf = buf;
        rand = new Random();
    }

    @Override
    public void run() {
        for (int n = 0; n < 10; n++){
            // escribe
            int idx = rand.nextInt(0, buf.getK());
            System.out.println("Escritor " + id + " escribe en posicion " + idx);
            buf.escribir(new Producto(id), idx);
        }
        System.out.println("Thread " + id + " finished.");
    }
}
