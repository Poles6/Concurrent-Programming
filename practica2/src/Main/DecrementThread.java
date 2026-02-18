package Main;

import lock.Lock;

public class DecrementThread extends Thread {
    private final int id;
    private final int N;
    private Main.Entero entero;
    private final Lock lock;

    public DecrementThread(int id, int N, Main.Entero entero, Lock lock) {
        this.id = id;
        this.N = N;
        this.entero = entero;
        this.lock = lock;
    }

    @Override
    public void run() {
        for (int n = 0; n < N; n++) {
            lock.take_lock(id);
            entero.restar(1);
            lock.release_lock(id);
        }
        System.out.println("Thread " + id + " finished.");
    }
}
