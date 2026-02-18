package producer_consumer;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MonitorPC_locks_cond implements MonitorPC {
    private int count = 0; // elementos en buffer
    private final int capacity; // capacidad maxima buffer

    private final Lock l = new ReentrantLock();
    private final Condition notEmpty  = l.newCondition();
    private final Condition notFull = l.newCondition();

    public MonitorPC_locks_cond(int k) {
        this.capacity = k;
    }

    @Override
    public void request_prod() {
        l.lock();
        try {
            while (count == capacity) notFull.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void release_prod() {
        count++;
        notEmpty.signal(); // notifica consumidores
        l.unlock();
    }

    @Override
    public void request_cons() {
        l.lock();
        try {
            while (count == 0) notEmpty.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void release_cons() {
        count--;
        notFull.signal(); // Se notifica a los productores
        l.unlock();
    }
}
