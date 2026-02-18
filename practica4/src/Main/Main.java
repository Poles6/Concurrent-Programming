package Main;

import increment_decrement.*;
import producer_consumer.*;
import readers_writers.*;

public class Main {
    public static void main(String[] args) {
        //IncrDecr();
        //ProdCons();
        ReadWrite();
    }

    private static void IncrDecr() {
        Entero entero = new Entero(0);
        int N = 5000; // Numero de iteraciones
        int M = 50; // numero de procesos

        MonitorID_sync msync = new MonitorID_sync();
        MonitorID_locks_cond mlc = new MonitorID_locks_cond();

        MonitorID m;
        m = mlc;

        Thread[] threads = new Thread[M];

        for (int i = 0; i < M / 2; i++) {
            threads[2 * i] = new DecrementThread(2 * i, N, entero, m);
            threads[2 * i + 1] = new IncrementThread(2 * i + 1, N, entero, m);

            threads[2 * i].start();
            threads[2 * i + 1].start();
        }

        for (int i = 0; i < M / 2; i++) {
            try {
                threads[2 * i].join();
                threads[2 * i + 1].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted");
            }
        }

        System.out.println(entero.print());
        System.out.println("All threads have finished.");
    }

    private static void ProdCons() {
        // PRODUCTOR-CONSUMIDOR N-M-K

        int N = 100; // Numero de productores
        int M = 100; // numero de consumidores
        int K = 100; // tamaño buffer

        MonitorPC_sync msync = new MonitorPC_sync();
        MonitorPC_locks_cond mlc = new MonitorPC_locks_cond(K);

        MonitorPC m;
        m = mlc;

        Almacen buf = new Almacen(K, m);

        Productor[] prod = new Productor[N]; // ids pares
        for (int i = 0; i < N; i++) {
            prod[i] = new Productor(2 * i, buf);
            prod[i].start();
        }

        Consumidor[] cons = new Consumidor[M]; // ids impares
        for (int i = 0; i < M; i++) {
            cons[i] = new Consumidor(2 * i + 1, buf);
            cons[i].start();
        }

        for (int i = 0; i < N; i++) {
            try {
                prod[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main.Main thread interrupted");
            }
        }
        for (int i = 0; i < M; i++) {
            try {
                cons[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main.Main thread interrupted");
            }
        }

        System.out.println("All threads have finished.");
    }

    private static void ReadWrite(){
        // LECTORES-ESCRITORES PASO DE TESTIGO

        int N = 100; // Numero de escritores
        int M = 100; // numero de lectores
        int K = 10; // tamaño de la libreria

        MonitorRW_sync msync = new MonitorRW_sync();
        MonitorRW_locks_cond mlc = new MonitorRW_locks_cond();

        MonitorRW m;
        m = mlc;

        Libreria libreria = new Libreria(K, m);

        Escritor[] escr = new Escritor[N]; // ids pares
        for (int i = 0; i < N; i++) {
            escr[i] = new Escritor(2*i, libreria);
            escr[i].start();
        }

        Lector[] lect = new Lector[M]; // ids impares
        for (int i = 0; i < M; i++) {
            lect[i] = new Lector(2*i + 1, libreria);
            lect[i].start();
        }

        for (int i = 0; i < N; i++) {
            try {
                lect[i].join();
            } catch (InterruptedException ex) {
                System.out.println("Main.Main thread interrupted");
            }
        }
        for (int i = 0; i < M; i++) {
            try {
                lect[i].join();
            } catch (InterruptedException ex) {
                System.out.println("Main.Main thread interrupted");
            }
        }

        System.out.println("All threads have finished.");
    }
}