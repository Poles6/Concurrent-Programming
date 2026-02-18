public class DecremIncremThread extends Thread {
    int id;
    int N;
    int sum;
    Main.Entero n;

    public DecremIncremThread(int id, int N, int sum, Main.Entero n) {
        this.id = id;
        this.N = N;
        this.sum = sum;
        this.n = n;
    }

    @Override
    public void run() {
        for (int i = 0; i < N; i++) {
            n.sumar(sum);
        }
        System.out.println("Thread " + id + " finished.");
    }
}
