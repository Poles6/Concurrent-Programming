package readers_writers;

import Main.Producto;

public class Libreria {
    private Producto[] libros;
    private final int k;
    private final MonitorRW m;

    public Libreria(int k, MonitorRW m) {
        this.k = k;
        libros = new Producto[k];
        this.m = m;
    }

    public void escribir(Producto producto, int pos) {
        m.request_escr();
        libros[pos] = producto;
        m.release_escr();
    }

    public Producto leer(int pos) {
        m.request_leer();
        Producto p = libros[pos];
        m.release_leer();
        return p;
    }

    public int getK(){
        return k;
    }
}
