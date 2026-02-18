package producer_consumer;

public class MonitorPC_sync implements MonitorPC {
    private boolean in = false;

    @Override
    public synchronized void request_prod(){
        try {
            while (in) wait();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        in = true;
    }

    @Override
    public synchronized void release_prod(){
        in = false;
        notify();
    }

    @Override
    public synchronized void request_cons(){
        try {
            while (in) wait();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        in = true;
    }

    @Override
    public synchronized void release_cons(){
        in = false;
        notify();
    }
}
