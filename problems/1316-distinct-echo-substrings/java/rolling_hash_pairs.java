class Solution {
    private static final long M1 = 1_000_000_007L;
    private static final long M2 = 998_244_353L;
    private static final long BASE = 131;
    private long[] h1;
    private long[] h2;
    private long[] p1;
    private long[] p2;

    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        h1 = new long[n + 1]; // h1[i]: hash of text[0 .. i) with the first modulus
        h2 = new long[n + 1]; // the same with a second modulus: two hashes rarely collide together
        p1 = new long[n + 1];
        p2 = new long[n + 1];
        p1[0] = 1;
        p2[0] = 1;
        for (int i = 0; i < n; i++) {
            h1[i + 1] = (h1[i] * BASE + text.charAt(i)) % M1;
            h2[i + 1] = (h2[i] * BASE + text.charAt(i)) % M2;
            p1[i + 1] = p1[i] * BASE % M1;
            p2[i + 1] = p2[i] * BASE % M2;
        }
        Set<Long> found = new HashSet<>();
        for (int half = 1; 2 * half <= n; half++) {
            for (int i = 0; i + 2 * half <= n; i++) {
                if (key(i, i + half) == key(i + half, i + 2 * half)) { // the two halves are equal
                    found.add(key(i, i + 2 * half)); // remember the echo string itself
                }
            }
        }
        return found.size();
    }

    /** Both hashes of text[from .. to) packed into one number. */
    private long key(int from, int to) {
        long a = ((h1[to] - h1[from] * p1[to - from]) % M1 + M1) % M1;
        long b = ((h2[to] - h2[from] * p2[to - from]) % M2 + M2) % M2;
        return a * M2 + b;
    }
}
