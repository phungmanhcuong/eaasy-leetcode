class Allocator {
    private final int[] owner; // which id uses each cell; 0 = free

    public Allocator(int n) {
        owner = new int[n];
    }

    public int allocate(int size, int mID) {
        int run = 0; // free cells in a row ending here
        for (int i = 0; i < owner.length; i++) {
            run = owner[i] == 0 ? run + 1 : 0;
            if (run == size) {
                int start = i - size + 1; // the leftmost block that fits
                for (int j = start; j <= i; j++) {
                    owner[j] = mID;
                }
                return start;
            }
        }
        return -1;
    }

    public int freeMemory(int mID) {
        int freed = 0;
        for (int i = 0; i < owner.length; i++) {
            if (owner[i] == mID) {
                owner[i] = 0;
                freed++;
            }
        }
        return freed;
    }
}
