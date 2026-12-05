class Solution {
    public int maxTotalReward(int[] rewardValues) {
        int[] v = rewardValues.clone();
        Arrays.sort(v);
        int top = v[v.length - 1];
        int words = (2 * top) / 64 + 2;
        long[] bits = new long[words]; // bit t set: total t can be reached
        bits[0] = 1;
        for (int i = 0; i < v.length; i++) {
            if (i > 0 && v[i] == v[i - 1]) {
                continue;
            }
            int x = v[i];
            long[] low = new long[x / 64 + 1]; // the reachable totals below x
            for (int w = 0; w < low.length; w++) {
                low[w] = bits[w];
            }
            if (x % 64 != 0) {
                low[x / 64] &= (1L << (x % 64)) - 1;
            } else {
                low[x / 64] = 0;
            }
            int wordShift = x / 64;
            int bitShift = x % 64;
            for (int w = 0; w < low.length; w++) { // OR in (low << x)
                if (low[w] == 0) {
                    continue;
                }
                bits[w + wordShift] |= low[w] << bitShift;
                if (bitShift != 0 && w + wordShift + 1 < words) {
                    bits[w + wordShift + 1] |= low[w] >>> (64 - bitShift);
                }
            }
        }
        for (int w = words - 1; w >= 0; w--) {
            if (bits[w] != 0) {
                return w * 64 + 63 - Long.numberOfLeadingZeros(bits[w]); // the highest reachable total
            }
        }
        return 0;
    }
}
