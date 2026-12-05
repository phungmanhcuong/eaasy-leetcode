class Solution {
    public int maxProduct(String s) {
        int n = s.length();
        int full = (1 << n) - 1;
        int[] len = new int[1 << n]; // palindrome length for palindromic masks, else 0
        for (int mask = 1; mask <= full; mask++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 1) {
                    sb.append(s.charAt(i));
                }
            }
            String t = sb.toString();
            if (t.equals(sb.reverse().toString())) {
                len[mask] = t.length();
            }
        }
        int best = 0;
        for (int a = 1; a <= full; a++) {
            if (len[a] == 0) {
                continue;
            }
            int rest = full ^ a; // positions not used by the first palindrome
            for (int b = rest; b > 0; b = (b - 1) & rest) {
                best = Math.max(best, len[a] * len[b]);
            }
        }
        return best;
    }
}
