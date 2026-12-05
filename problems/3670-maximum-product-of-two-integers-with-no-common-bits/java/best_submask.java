class Solution {
    public long maxProduct(int[] nums) {
        int top = 0;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        int bits = 1;
        while ((1 << bits) <= top) {
            bits++;
        }
        int full = (1 << bits) - 1;
        int[] best = new int[1 << bits]; // best[mask]: largest number whose bits lie inside mask
        for (int x : nums) {
            best[x] = Math.max(best[x], x);
        }
        for (int b = 0; b < bits; b++) {
            for (int mask = 0; mask <= full; mask++) {
                if ((mask >> b & 1) == 1) {
                    best[mask] = Math.max(best[mask], best[mask ^ (1 << b)]); // drop bit b
                }
            }
        }
        long answer = 0;
        for (int x : nums) {
            answer = Math.max(answer, (long) x * best[full & ~x]); // a partner using none of x's bits
        }
        return answer;
    }
}
