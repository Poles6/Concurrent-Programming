public class Main {
    public static class Entero {
        private  int n;

        public Entero() {
            this.n = 0;
        }

        public void sumar(int sum){
            this.n += sum;
        }

        public int print(){
            return this.n;
        }
    }

    public static void main(String[] args) {
        //ex1();
        //ex2();
        ex3();
    }

    private static void ex1(){
        int N = 5; // Número de threads
        WorkerThread[] threads = new WorkerThread[N];

        for (int i = 0; i < N; i++) {
            int sleepTime = (i + 1) * 500; // Asigna un T diferente para cada thread
            threads[i] = new WorkerThread(i, sleepTime);
            threads[i].start();
        }

        for (int i = 0; i < N; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted while waiting for Thread " + i);
            }
        }

        System.out.println("All threads have finished.");
    }

    private static void ex2(){
        Entero n = new Entero();
        int M = 500, N = 5;
        DecremIncremThread[] incremThread = new DecremIncremThread[M];
        DecremIncremThread[] decremThread = new DecremIncremThread[M];

        for (int i = 0; i < M; i++) {
            incremThread[i] = new DecremIncremThread(2*i, N, 1, n);
            decremThread[i] = new DecremIncremThread(2*i + 1, N, -1, n);

            incremThread[i].start();
            decremThread[i].start();
        }

        for (int i = 0; i < N; i++) {
            try {
                incremThread[i].join();
                decremThread[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted while waiting for Thread " + i);
            }
        }

        System.out.println("Valor de n: " + n.print());
    }

    private static void ex3(){
        int N = 2;
        int[][] A = new int[N][N];
        int[][] B = new int[N][N];
        int[][] C = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = i*N + j;
                B[i][j] = i*N + j;
            }
        }

        MultMatrizThread[] threads = new MultMatrizThread[N];

        for (int i = 0; i < N; i++) {
            threads[i] = new MultMatrizThread(i, A, B, N, C);
            threads[i].start();
        }

        for (int i = 0; i < N; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted while waiting for Thread " + i);
            }
        }

        for (int i = 0; i < N; ++i){
            for (int j = 0; j < N; ++j) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }
    }
}