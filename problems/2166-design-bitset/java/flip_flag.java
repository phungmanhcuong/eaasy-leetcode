class Bitset {
    private final boolean[] stored; // the real bit is stored[i] XOR flipped
    private boolean flipped = false;
    private int ones = 0; // the real number of 1s
    private final int size;

    public Bitset(int size) {
        this.size = size;
        stored = new boolean[size];
    }

    public void fix(int idx) {
        if (stored[idx] == flipped) { // the real bit is 0
            stored[idx] = !flipped;
            ones++;
        }
    }

    public void unfix(int idx) {
        if (stored[idx] != flipped) { // the real bit is 1
            stored[idx] = flipped;
            ones--;
        }
    }

    public void flip() {
        flipped = !flipped; // every bit changes at once
        ones = size - ones;
    }

    public boolean all() {
        return ones == size;
    }

    public boolean one() {
        return ones > 0;
    }

    public int count() {
        return ones;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(size);
        for (boolean b : stored) {
            sb.append(b != flipped ? '1' : '0');
        }
        return sb.toString();
    }
}
