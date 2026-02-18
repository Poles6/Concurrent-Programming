class WorkerThread extends Thread {
    private int id;
    private int sleepTime;

    public WorkerThread(int id, int sleepTime) {
        this.id = id;
        this.sleepTime = sleepTime;
    }

    @Override
    public void run() {
        System.out.println("Thread " + id + " started.");
        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            System.out.println("Thread " + id + " was interrupted.");
        }
        System.out.println("Thread " + id + " finished.");
    }
}