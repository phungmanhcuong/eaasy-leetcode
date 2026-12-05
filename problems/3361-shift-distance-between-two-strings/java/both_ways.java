class Solution {
    public long shiftDistance(String s, String t, int[] nextCost, int[] previousCost) {
        long[] fwd = new long[53]; // fwd[i]: cost of forward steps from letter 0 up to position i (alphabet twice)
        long[] bwd = new long[53]; // bwd[i]: cost of backward steps from position i down to 0
        for (int i = 0; i < 52; i++) {
            fwd[i + 1] = fwd[i] + nextCost[i % 26]; // step from letter i to i + 1
            bwd[i + 1] = bwd[i] + previousCost[(i + 1) % 26]; // step from letter i + 1 back to i
        }
        long total = 0;
        for (int i = 0; i < s.length(); i++) {
            int a = s.charAt(i) - 'a';
            int b = t.charAt(i) - 'a';
            int up = b >= a ? b : b + 26; // forward target, maybe in the second copy
            int down = a >= b ? a : a + 26; // backward start, maybe in the second copy
            long forward = fwd[up] - fwd[a];
            long backward = bwd[down] - bwd[b];
            total += Math.min(forward, backward);
        }
        return total;
    }
}
