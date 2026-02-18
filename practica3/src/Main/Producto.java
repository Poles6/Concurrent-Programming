package Main;

public class Producto {
    int val;

    public Producto(int val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return "Producto:" + val;
    }
}
