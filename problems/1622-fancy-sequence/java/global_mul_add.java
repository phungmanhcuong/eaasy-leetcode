class Fancy {
    private static final long MOD = 1_000_000_007;
    private final List<Long> stored = new ArrayList<>();
    private long mul = 1; // every real value = stored * mul + add  (mod p)
    private long add = 0;

    public Fancy() {
    }

    public void append(int val) {
        // undo the current rule for this new number, so applying the rule later gives back val
        stored.add(((val - add) % MOD + MOD) % MOD * inverse(mul) % MOD);
    }

    public void addAll(int inc) {
        add = (add + inc) % MOD;
    }

    public void multAll(int m) {
        mul = mul * m % MOD;
        add = add * m % MOD;
    }

    public int getIndex(int idx) {
        if (idx >= stored.size()) {
            return -1;
        }
        return (int) ((stored.get(idx) * mul + add) % MOD);
    }

    private long inverse(long x) { // x^(p - 2) mod p (Fermat's little theorem)
        long result = 1;
        long base = x % MOD;
        for (long e = MOD - 2; e > 0; e >>= 1) {
            if ((e & 1) == 1) {
                result = result * base % MOD;
            }
            base = base * base % MOD;
        }
        return result;
    }
}
