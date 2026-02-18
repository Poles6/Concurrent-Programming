package readers_writers;

import java.util.Random;

public class Lector extends Thread {
    private final int id;
    private Libreria buf;
    private final Random rand;

    public Lector(int id, Libreria buf) {
        this.id = id;
        this.buf = buf;
        this.rand = new Random();
    }

    @Override
    public void run() {
        for (int n = 0; n < 10; n++){
            // lee
            int idx = rand.nextInt(0, buf.getK());
            System.out.println("readers_writers.Lector " + id + " lee la posicion " + idx + " = " +
                    buf.leer(idx));
        }
        System.out.println("Thread " + id + " finished.");
    }
}
