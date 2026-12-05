class Solution {
    public int maxPartitionsAfterOperations(String s, int k) {
        int n = s.length();
        int[] leftParts = new int[n + 1]; // finished pieces in s[0..i-1] (cutting from the left)
        int[] leftMask = new int[n + 1]; // letters of the open piece there
        for (int i = 0; i < n; i++) {
            int bit = 1 << (s.charAt(i) - 'a');
            int mask = leftMask[i] | bit;
            if (Integer.bitCount(mask) > k) {
                leftParts[i + 1] = leftParts[i] + 1; // s[i] starts a new piece
                leftMask[i + 1] = bit;
            } else {
                leftParts[i + 1] = leftParts[i];
                leftMask[i + 1] = mask;
            }
        }
        int[] rightParts = new int[n + 1]; // the same for s[i..n-1], cutting from the right
        int[] rightMask = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int bit = 1 << (s.charAt(i) - 'a');
            int mask = rightMask[i + 1] | bit;
            if (Integer.bitCount(mask) > k) {
                rightParts[i] = rightParts[i + 1] + 1;
                rightMask[i] = bit;
            } else {
                rightParts[i] = rightParts[i + 1];
                rightMask[i] = mask;
            }
        }
        int best = leftParts[n] + 1; // no change at all
        for (int i = 0; i < n; i++) { // change s[i]
            int lm = leftMask[i];
            int rm = rightMask[i + 1];
            int base = leftParts[i] + rightParts[i + 1];
            int union = Integer.bitCount(lm | rm);
            int got;
            if (Integer.bitCount(lm) == k && Integer.bitCount(rm) == k && union < 26) {
                got = base + 3; // a fresh letter fits in neither open piece: it stands alone
            } else if (union + 1 <= k) {
                got = base + 1; // everything around i must stay in one piece
            } else {
                got = base + 2; // a letter can be chosen that forces one cut
            }
            best = Math.max(best, got);
        }
        return best;
    }
}
