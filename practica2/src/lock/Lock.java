package lock;

public interface Lock {
    public void take_lock(int i);
    public void release_lock(int i);
}
