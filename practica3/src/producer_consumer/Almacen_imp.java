package producer_consumer;

import Main.Producto;

import java.util.concurrent.Semaphore;

public class Almacen_imp implements Almacen {
    private Producto[] productos;
    private int ini;
    private int fin;
    private final int k;
    private final Semaphore mutex;
    private final Semaphore empty;
    private final Semaphore full;

    public Almacen_imp(int k) {
        this.ini = this.fin = 0;
        this.k = k;
        productos = new Producto[k];
        this.mutex = new Semaphore(1);
        this.empty = new Semaphore(1);
        this.full = new Semaphore(0);
    }

    private void request_prod(){
        try{
            empty.acquire();
            mutex.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void release_prod(){
        mutex.release();
        full.release();
    }

    @Override
    public void almacenar(Producto producto) {
        request_prod();
        fin = (fin + 1) % k;
        productos[fin] = producto;
        release_prod();
    }

    private void request_cons(){
        try{
            full.acquire();
            mutex.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void release_cons(){
        mutex.release();
        empty.release();
    }

    @Override
    public Producto extraer() {
        request_cons();
        Producto producto = productos[ini];
        ini = (ini + 1) % k;
        release_cons();
        return producto;
    }
}
