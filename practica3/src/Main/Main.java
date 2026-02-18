package Main;

import increment_decrement.*;
import producer_consumer.*;
import readers_writers.*;

import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        //ex1();
        //ex2();
        //ex3();
        ex4();
    }

    private static void ex1(){
        // SEMÁFORO PARA INCREMENTAR/DECREMENTAR INTEGER
        Entero entero = new Entero(0);
        int N = 100; // Numero de iteraciones
        int M = 100; // numero de procesos

        Thread[] threads = new Thread[M];
        Semaphore mutex = new Semaphore(1);

        for (int i = 0; i < M/2; i++) {
            threads[2*i] = new DecrementThread(2*i, N, entero, mutex);
            threads[2*i+1] = new IncrementThread(2*i+1, N, entero, mutex);

            threads[2*i].start();
            threads[2*i+1].start();
        }

        for (int i = 0; i < M/2; i++) {
            try {
                threads[2*i].join();
                threads[2*i+1].join();
            } catch (InterruptedException e) {
                System.out.println("Main.Main thread interrupted");
            }
        }

        System.out.println(entero.print());
        System.out.println("All threads have finished.");
    }

    private static void ex2(){
        // PRODUCTOR-CONSUMIDOR N-M-1

        int N = 100; // Numero de productores
        int M = 100; // numero de consumidores

        Almacen a = new Almacen_imp(1);

        Productor[] prod = new Productor[N]; // ids pares
        for (int i = 0; i < N; i++) {
            prod[i] = new Productor(2*i, a);
            prod[i].start();
        }

        Consumidor[] cons = new Consumidor[M]; // ids impares
        for (int i = 0; i < M; i++) {
            cons[i] = new Consumidor(2*i + 1, a);
            cons[i].start();
        }

        for (int i = 0; i < N; i++) {
            try {
                prod[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted");
            }
        }
        for (int i = 0; i < M; i++) {
            try {
                cons[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted");
            }
        }

        System.out.println("All threads have finished.");
    }

    private static void ex3(){
        // PRODUCTOR-CONSUMIDOR N-M-K

        int N = 100; // Numero de productores
        int M = 100; // numero de consumidores
        int K = 100; // tamaño buffer

        Almacen a = new Almacen_imp(K);

        Productor[] prod = new Productor[N]; // ids pares
        for (int i = 0; i < N; i++) {
            prod[i] = new Productor(2*i, a);
            prod[i].start();
        }

        Consumidor[] cons = new Consumidor[M]; // ids impares
        for (int i = 0; i < M; i++) {
            cons[i] = new Consumidor(2*i + 1, a);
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

    private static void ex4(){
        // LECTORES-ESCRITORES PASO DE TESTIGO

        int N = 100; // Numero de escritores
        int M = 100; // numero de lectores
        int K = 10; // tamaño de la libreria

        int nr = 0, dr = 0;
        int nw = 0, dw = 0;

        Libreria libreria = new Libreria_imp(K);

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