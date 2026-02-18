package lock;

import java.util.concurrent.atomic.AtomicInteger;

public class Ticket implements Lock {
    volatile AtomicInteger number;
    volatile int next;
    volatile int[] turn;

    public Ticket(int n){
        this.number = new AtomicInteger(0);
        this.next = 0;
        this.turn = new int[n];

        for (int i = 0; i < n; i++) {
            turn[i] = -1;
        }
    }

    @Override
    public void take_lock(int i) {
        turn[i] = number.getAndIncrement(); turn = turn;
        while(turn[i] != next);
    }

    @Override
    public void release_lock(int i) {
        next = next + 1;
    }
}
