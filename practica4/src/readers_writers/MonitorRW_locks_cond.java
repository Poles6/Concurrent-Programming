package readers_writers;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MonitorRW_locks_cond implements MonitorRW {
    private int nr = 0;
    private int nw = 0;

    private final Lock l = new ReentrantLock();
    private final Condition readers = l.newCondition();
    private final Condition writers = l.newCondition();

    @Override
    public void request_escr() {
        l.lock();
        try {
            while (nw > 0) readers.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        nr = nr + 1;
        l.unlock();
    }

    @Override
    public void release_escr() {
        l.lock();
        nr = nr - 1;
        readers.signal();
        l.unlock();
    }

    @Override
    public void request_leer() {
        l.lock();
        try {
            while(nr > 0 || nw > 0) writers.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        nw = nw + 1;
        l.unlock();
    }

    @Override
    public void release_leer() {
        l.lock();
        nw = nw - 1;
        readers.signalAll();
        writers.signal();
        l.unlock();
    }
}
