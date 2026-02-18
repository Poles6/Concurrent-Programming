package readers_writers;

public interface MonitorRW {
    public void request_escr();
    public void release_escr();

    public void request_leer();
    public void release_leer();
}
