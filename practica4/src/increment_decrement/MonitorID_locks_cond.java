package increment_decrement;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MonitorID_locks_cond implements MonitorID {
    private final Lock l = new ReentrantLock();
    private final Condition cond = l.newCondition();
    private boolean in;

    public MonitorID_locks_cond() {
        in = false;
    }

    @Override
    public void take() {
        l.lock();
        try {
            while(in) cond.await();
            in = true;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        l.unlock();
    }

    @Override
    public void release() {
        l.lock();
        in = false;
        cond.signal();
        l.unlock();
    }
}
