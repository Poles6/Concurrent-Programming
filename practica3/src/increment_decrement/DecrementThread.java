package increment_decrement;

import Main.Entero;

import java.util.concurrent.Semaphore;

public class DecrementThread extends Thread {
    private final int id;
    private final int N;
    private Entero entero;
    private final Semaphore mutex;

    public DecrementThread(int id, int N, Entero entero, Semaphore mutex) {
        this.id = id;
        this.N = N;
        this.entero = entero;
        this.mutex = mutex;
    }

    @Override
    public void run() {
        for (int n = 0; n < N; n++) {
            try {
                mutex.acquire();
                entero.restar(1);
                mutex.release();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Thread " + id + " finished.");
    }
}
