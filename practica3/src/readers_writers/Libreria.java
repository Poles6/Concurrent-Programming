package readers_writers;

import Main.Producto;

public interface Libreria {

    public void escribir(Producto producto, int pos);

    public Producto leer(int pos);

    public int getK();
}
