package Main;

import lock.Bakery;
import lock.Lock;
import lock.RompeEmpate;
import lock.Ticket;

public class Main {
    public static class Entero {
        private int n;

        public Entero(int val) {
            this.n = val;
        }

        public void sumar(int sum){
            this.n += sum;
        }

        public void restar(int rest){
            this.n -= rest;
        }

        public int print(){
            return this.n;
        }
    }

    public static void main(String[] args) {
        //ex1();
        ex2();
    }

    private static void ex1(){
        Entero entero = new Entero(0);
        int N = 50000; // Numero de iteraciones
        int M = 2; // numero de procesos

        RompeEmpate lock_rompe = new RompeEmpate(M);
        Ticket lock_tick = new Ticket(M);
        Bakery lock_bake = new Bakery(M);

        Lock lock;
        lock = lock_tick;

        DecrementThread decrement_thread = new DecrementThread(0, N, entero, lock);
        IncrementThread increment_thread = new IncrementThread(1, N, entero, lock);

        decrement_thread.start();
        increment_thread.start();

        try {
            decrement_thread.join();
            increment_thread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        System.out.println(entero.print());

        System.out.println("All threads have finished.");
    }

    private static void ex2(){
        Entero entero = new Entero(0);
        int N = 50; // Numero de iteraciones
        int M = 2*50; // numero procesos

        RompeEmpate lock_rompe = new RompeEmpate(M);
        Ticket lock_tick = new Ticket(M);
        Bakery lock_bake = new Bakery(M);

        Lock lock;
        lock = lock_tick;

        Thread[] threads = new Thread[M];

        for (int i = 0; i < M/2; i++) {
            threads[2*i] = new DecrementThread(2*i, N, entero, lock);
            threads[2*i+1] = new IncrementThread(2*i+1, N, entero, lock);

            threads[2*i].start();
            threads[2*i+1].start();
        }

        for (int i = 0; i < M/2; i++) {
            try {
                threads[2*i].join();
                threads[2*i+1].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted");
            }
        }

        System.out.println(entero.print());
        System.out.println("All threads have finished.");
    }
}