package lock;

public class RompeEmpate implements Lock {
    private final  int n;
    volatile int[] in;
    volatile int[] last;

    public RompeEmpate(int n){
        this.n = n;
        this.in = new int[n];
        this.last = new int[n];

        for (int i = 0; i < n; i++){
            in[i] = -1; last[i] = -1;
        }
    }

    @Override
    public void take_lock(int i){
        for (int j = 0; j < n; j++) {
            in[i] = j; in = in;
            last[j] = i; last = last;
            for (int k = 0; k < n; k++){
                if (k == i) continue;
                while (in[k] >= in[i] && last[j] == i);
            }
        }
    }

    @Override
    public void release_lock(int i){
        in[i] = -1;
    }
}
