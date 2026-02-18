package readers_writers;

public class MonitorRW_sync implements MonitorRW {
    private int nr = 0;
    private int nw = 0;

    @Override
    public synchronized void request_escr() {
        try {
            while(nw > 0) wait();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        nr = nr + 1;
    }

    @Override
    public synchronized void release_escr() {
        nr = nr - 1;
        if (nr == 0) notify();
    }

    @Override
    public synchronized void request_leer() {
        try {
            while (nr > 0 || nw > 0) wait();
        } catch (InterruptedException e) {
                throw new RuntimeException(e);
        }
        nw = nw + 1;
    }

    @Override
    public synchronized void release_leer() {
        nw = nw - 1;
        notifyAll();
    }
}
