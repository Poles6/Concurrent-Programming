package increment_decrement;

public class IncrementThread extends Thread {
    private final int id;
    private final int N;
    private Main.Entero entero;
    private final MonitorID m;

    public IncrementThread(int id, int N, Main.Entero entero, MonitorID m) {
        this.id = id;
        this.N = N;
        this.entero = entero;
        this.m = m;
    }

    @Override
    public void run() {
        for (int n = 0; n < N; n++) {
            m.take();
            entero.sumar(1);
            m.release();
        }
        System.out.println("Thread " + id + " finished.");
    }
}
