package lock;

public class Bakery implements Lock {
    private final int n;
    volatile int[] turn;

    public Bakery(int n){
        this.n = n;
        this.turn = new int[n];

        for (int i = 0; i < n; i++){
            turn[i] = -1;
        }
    }

    @Override
    public void take_lock(int i) {
        turn[i] = 0; turn = turn;
        turn[i] = max() + 1; turn = turn;
        for(int j = 0; j < n; j++){
            if (j == i) continue;
            while(turn[j] != -1 && comparator(turn[j], j, turn[i], i));
        }
    }

    @Override
    public void release_lock(int i) {
        turn[i] = -1;
    }

    private boolean comparator(int ta, int a, int tb, int b){
        // (ta, a) << (tb, b)
        return ta < tb || (ta == tb && a < b);
    }

    private int max() {
        int max = turn[0];
        for (int i = 1; i < n; i++) {
            max = Math.max(max, turn[i]);
        }
        return max;
    }

}
