package producer_consumer;

import Main.Producto;

public class Almacen {
    private Producto[] productos;
    private int ini;
    private int fin;
    private final int k;
    private final MonitorPC m;

    public Almacen(int k, MonitorPC m) {
        this.ini = this.fin = 0;
        this.k = k;
        productos = new Producto[k];
        this.m = m;
    }

    public void almacenar(Producto producto) {
        m.request_prod();
        fin = (fin + 1) % k;
        productos[fin] = producto;
        m.release_prod();
    }

    public Producto extraer() {
        m.request_cons();
        Producto producto = productos[ini];
        ini = (ini + 1) % k;
        m.release_cons();
        return producto;
    }
}
