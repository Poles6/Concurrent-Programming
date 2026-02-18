package readers_writers;

import Main.Producto;

import java.util.concurrent.Semaphore;

public class Libreria_imp implements Libreria {
    private Producto[] libros;
    private final int k;
    private final Semaphore e;
    private final Semaphore r;
    private final Semaphore w;
    private volatile int nr, dr, nw, dw;

    public Libreria_imp(int k) {
        this.k = k;
        libros = new Producto[k];
        this.e = new Semaphore(1);
        this.r = new Semaphore(0);
        this.w = new Semaphore(0);
        this.nr = this.dr = this.nw = this.dw = 0;
    }

    private void request_escr() {
        try {
            e.acquire();
            if (nr > 0 || nw > 0) {
                dw = dw + 1;
                e.release();
                w.acquire();
            }

            nw = nw + 1;
            e.release();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void release_escr(){
        try {
            e.acquire();
            nw = nw - 1;
            if (dr > 0){
                dr = dr - 1;
                r.release(); // paso de testigo
            }
            else if (dw > 0){
                dw = dw - 1;
                w.release();
            }
            else e.release();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void escribir(Producto producto, int pos) {
        request_escr();
        libros[pos] = producto;
        release_escr();
    }

    private void request_leer() {
        try {
            e.acquire();
            if (nw > 0) {
                dr = dr + 1;
                e.release();
                r.acquire(); // recibe testigo
            }

            nr = nr + 1;
            if (dr > 0) {
                dr = dr - 1;
                r.release(); // paso de testigo
            } else e.release();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void release_leer(){
        try {
            e.acquire();
            nr = nr - 1;
            if (nr == 0 && dw > 0){
                dw = dw - 1;
                w.release();
            }
            else e.release();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public Producto leer(int pos) {
        request_leer();
        Producto p = libros[pos];
        release_leer();
        return p;
    }

    @Override
    public int getK(){
        return k;
    }
}
