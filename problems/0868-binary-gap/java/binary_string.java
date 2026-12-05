class Solution {
    public int binaryGap(int n) {
        String bits = Integer.toBinaryString(n);
        int best = 0;
        int last = -1;
        for (int i = 0; i < bits.length(); i++) {
            if (bits.charAt(i) == '1') {
                if (last >= 0) {
                    best = Math.max(best, i - last);
                }
                last = i;
            }
        }
        return best;
    }
}
