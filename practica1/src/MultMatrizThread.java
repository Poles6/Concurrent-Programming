public class MultMatrizThread extends Thread {
    private int id;
    private int i;
    private int[][] A;
    private int[][] B;
    private int[][] C;
    private int n;

    public MultMatrizThread(int i, int[][] A, int[][] B, int n, int[][] C) {
        this.i = i;
        this.A = A;
        this.B = B;
        this.C = C;
        this.n = n;

        this.id = i;
    }

    @Override
    public void run() {
        for (int j = 0; j < n; j++) {
            int sum = 0;
            for (int k = 0; k < n; k++) {
                sum += A[i][k] * B[k][j];
            }
            C[i][j] = sum;
        }
        System.out.println("Thread " + id + " finished.");
    }
}
