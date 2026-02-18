package increment_decrement;

public class MonitorID_sync implements MonitorID {
    private boolean in = false;

    @Override
    public synchronized void take(){
        try {
            while (in) wait();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        in = true;
    }

    @Override
    public synchronized void release(){
        in = false;
        notify();
    }
}
