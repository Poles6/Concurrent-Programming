package producer_consumer;

public interface MonitorPC {
    public void request_prod();
    public void release_prod();

    public void request_cons();
    public void release_cons();

}
