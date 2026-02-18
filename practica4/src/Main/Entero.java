package Main;

public class Entero {
    private int n;

    public Entero(int val) {
        this.n = val;
    }

    public void sumar(int sum) {
        this.n += sum;
    }

    public void restar(int rest) {
        this.n -= rest;
    }

    public int print() {
        return this.n;
    }
}
